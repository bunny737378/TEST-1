package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ozk {
    public static final ozk q;
    public static final ozk t;
    public static final /* synthetic */ ozk[] u;

    static {
        ozk ozkVar = new ozk("CONSENT", 0);
        q = ozkVar;
        ozk ozkVar2 = new ozk("LEGITIMATE_INTEREST", 1);
        ozk ozkVar3 = new ozk("FLEXIBLE_CONSENT", 2);
        ozk ozkVar4 = new ozk("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        t = ozkVar4;
        u = new ozk[]{ozkVar, ozkVar2, ozkVar3, ozkVar4};
    }

    public static ozk[] values() {
        return (ozk[]) u.clone();
    }
}
