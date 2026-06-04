package com.toast.storefront

import com.google.inject.Guice
import com.toast.storefront.di.StorefrontModule
import com.toast.storefront.resources.CartResource
import com.toast.storefront.resources.MenuResource
import com.toast.storefront.resources.OrderResource
import io.dropwizard.core.Application
import io.dropwizard.core.setup.Bootstrap
import io.dropwizard.core.setup.Environment
import io.dropwizard.db.DataSourceFactory
import io.dropwizard.jdbi3.JdbiFactory
import io.dropwizard.migrations.MigrationsBundle

class StorefrontApplication : Application<StorefrontConfiguration>() {

    override fun getName() = "toast-storefront-service"

    override fun initialize(bootstrap: Bootstrap<StorefrontConfiguration>) {
        bootstrap.addBundle(object : MigrationsBundle<StorefrontConfiguration>() {
            override fun getDataSourceFactory(config: StorefrontConfiguration): DataSourceFactory =
                config.database
        })
    }

    override fun run(config: StorefrontConfiguration, env: Environment) {
        val factory = JdbiFactory()
        val jdbi = factory.build(env, config.database, "postgresql")

        val injector = Guice.createInjector(StorefrontModule(jdbi))

        env.jersey().register(injector.getInstance(MenuResource::class.java))
        env.jersey().register(injector.getInstance(CartResource::class.java))
        env.jersey().register(injector.getInstance(OrderResource::class.java))
    }
}

fun main(args: Array<String>) {
    StorefrontApplication().run(*args)
}
