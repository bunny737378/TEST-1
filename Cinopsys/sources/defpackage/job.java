package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class job {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[kob.values().length];
        try {
            iArr[kob.RESTORE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[kob.PURCHASE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[kob.UNSYNCED_ACTIVE_PURCHASES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
