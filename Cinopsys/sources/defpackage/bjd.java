package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface bjd extends AutoCloseable {
    default boolean P() {
        throw new zca(this + " does not implement inTransaction().");
    }

    jjd f0(String str);
}
