package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class rtb {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ntb.values().length];
        try {
            iArr[ntb.SUBS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ntb.INAPP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ntb.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
