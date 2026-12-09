package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class mjc {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[gla.values().length];
        try {
            iArr[gla.FREE_TRIAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[gla.SINGLE_PAYMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[gla.DISCOUNTED_RECURRING_PAYMENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[ntb.values().length];
        try {
            iArr2[ntb.SUBS.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
