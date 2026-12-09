package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class foa {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[cs7.values().length];
        try {
            iArr[cs7.ON_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[cs7.ON_STOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[cs7.ON_DESTROY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
