-keep class eu.kanade.tachiyomi.source.model.** { public protected *; }
-keep class eu.kanade.tachiyomi.source.online.** { public protected *; }
-keep class eu.kanade.tachiyomi.source.** extends eu.kanade.tachiyomi.source.Source { public protected *; }
# Returned by PagePreviewSource implementations in extensions
-keep class eu.kanade.tachiyomi.source.PagePreviewPage { public protected *; }
-keep class eu.kanade.tachiyomi.source.PagePreviewInfo { public protected *; }
# tachiyomix 1.7: implemented by extensions without extending Source
-keep class eu.kanade.tachiyomi.source.ResolvableSource { public protected *; }
-keep class eu.kanade.tachiyomi.source.ResolvableSource$Resource* { public protected *; }

-keep,allowoptimization class eu.kanade.tachiyomi.util.ImageDecoder { public protected *; }
-keep,allowoptimization class eu.kanade.tachiyomi.util.JsoupExtensionsKt { public protected *; }

-keep class exh.metadata.** { public protected *; }