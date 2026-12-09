package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class vx3 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[j4d.values().length];
        try {
            iArr[j4d.API.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[j4d.BLOB.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
