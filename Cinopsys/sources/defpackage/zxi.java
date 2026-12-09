package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class zxi {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[yxi.values().length];
        try {
            iArr[yxi.NOT_REQUESTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[yxi.VERIFIED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[yxi.FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[yxi.VERIFIED_ON_DEVICE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
