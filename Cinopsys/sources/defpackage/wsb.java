package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class wsb {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[mtb.values().length];
        try {
            iArr[mtb.SUBS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[mtb.INAPP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[mtb.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
