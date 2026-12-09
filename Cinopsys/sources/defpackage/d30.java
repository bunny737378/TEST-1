package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class d30 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[y7b.values().length];
        try {
            iArr[y7b.EASE_IN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[y7b.EASE_OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[y7b.EASE_IN_OUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[y7b.LINEAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
