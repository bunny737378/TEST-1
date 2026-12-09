package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class qyd {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[cs7.values().length];
        try {
            iArr[cs7.ON_RESUME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[cs7.ON_PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
