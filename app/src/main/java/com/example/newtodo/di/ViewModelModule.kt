package com.example.newtodo.di

import com.example.newtodo.data.repo.RepoImpl
import com.example.newtodo.domain.repo.Repo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
interface ViewModelModule {

    @Binds
    @ViewModelScoped
    fun provideRepo(repoImpl: RepoImpl): Repo

}