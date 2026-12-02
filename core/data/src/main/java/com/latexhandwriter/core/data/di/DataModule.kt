package com.latexhandwriter.core.data.di

import com.latexhandwriter.core.domain.HandwritingRecognizer
import com.latexhandwriter.core.domain.LatexDocumentGenerator
import com.latexhandwriter.core.data.LatexDocumentGeneratorImpl
import com.latexhandwriter.core.data.MlHandwritingRecognizer
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

    @Binds
    @Singleton
    fun bindLatexDocumentGenerator(impl: LatexDocumentGeneratorImpl): LatexDocumentGenerator

    @Provides
    @Singleton
    fun provideHandwritingRecognizer(): HandwritingRecognizer = MlHandwritingRecognizer()
}
