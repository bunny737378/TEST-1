package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class nc3 extends Error {
    public nc3() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public nc3(String str, Throwable th) {
        super(str, th);
    }
}
