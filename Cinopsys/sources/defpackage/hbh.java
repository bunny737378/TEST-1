package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class hbh {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[cbh.values().length];
        try {
            iArr[cbh.Title.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[cbh.TitleAndDescription.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
