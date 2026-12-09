package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface tka extends AutoCloseable {
    void U(Object obj);

    void a();

    @Override // java.lang.AutoCloseable
    default void close() {
        a();
    }

    Object q();
}
