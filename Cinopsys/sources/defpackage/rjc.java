package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class rjc {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[qjc.values().length];
        try {
            iArr[qjc.REVENUECAT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[qjc.MY_APP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
