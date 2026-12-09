package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface jjd extends AutoCloseable {
    void A(int i, String str);

    default boolean C() {
        return getLong(0) != 0;
    }

    String L(int i);

    boolean Z();

    void e(int i, long j);

    void f(int i, byte[] bArr);

    byte[] getBlob(int i);

    int getColumnCount();

    String getColumnName(int i);

    double getDouble(int i);

    long getLong(int i);

    void h(double d, int i);

    boolean isNull(int i);

    void j(int i);

    void k();

    void reset();
}
