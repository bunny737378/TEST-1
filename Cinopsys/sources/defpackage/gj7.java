package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public enum gj7 implements d67 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("UNKNOWN_DIMENSION_TYPE"),
    t("EXACT"),
    u("WRAP"),
    v("FILL"),
    w("EXPAND"),
    x("UNRECOGNIZED");

    public final int q;

    gj7(String str) {
        this.q = i;
    }

    public final int a() {
        if (this != x) {
            return this.q;
        }
        ds.i("Can't get the number of an unknown enum value.");
        return 0;
    }
}
