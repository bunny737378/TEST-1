package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class h2f {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[gs4.values().length];
        try {
            iArr[gs4.DISABLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[gs4.INFORMATIONAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
