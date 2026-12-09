package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class hs4 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[fs4.values().length];
        try {
            iArr[fs4.DISABLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[fs4.INFORMATIONAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
