package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 sja[], still in use, count: 1, list:
  (r0v1 sja[]) from 0x005e: CONSTRUCTOR (r0v1 sja[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:95) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class sja {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("DAYS_1_BEFORE", "1d_before"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("HOURS_3_BEFORE", "3h_before"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("HOURS_1_BEFORE", "1h_before"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("MINUTES_30_BEFORE", "30min_before"),
    v("WHEN_AVAILABLE", "when_available"),
    /* JADX INFO: Fake field, exist only in values array */
    EF71("HOURS_3_AFTER", "3h_after"),
    /* JADX INFO: Fake field, exist only in values array */
    EF83("DAYS_1_AFTER", "1d_after");

    public static final er4 u = new er4(25);
    public static final /* synthetic */ ws4 x;
    public final String q;
    public final long t;

    static {
        x = new ws4(new sja[]{r0, r1, r2, r3, r4, new sja("HOURS_3_AFTER", "3h_after"), new sja("DAYS_1_AFTER", "1d_after")});
    }

    public sja(String str, String str2) {
        super(str, i);
        this.q = str2;
        this.t = j;
    }

    public static sja valueOf(String str) {
        return (sja) Enum.valueOf(sja.class, str);
    }

    public static sja[] values() {
        return (sja[]) w.clone();
    }

    public final long a() {
        return this.t;
    }
}
