package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class yc4 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[nab.values().length];
        try {
            iArr[nab.GREEDY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[nab.LAZY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
