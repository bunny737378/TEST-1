package defpackage;

import com.cinopsys.movieshows.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 h66[], still in use, count: 1, list:
  (r0v1 h66[]) from 0x004e: CONSTRUCTOR (r0v1 h66[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:79) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class h66 {
    /* JADX INFO: Fake field, exist only in values array */
    EF11(R.string.whats_new_switch_body, "SWITCH"),
    /* JADX INFO: Fake field, exist only in values array */
    EF25(R.string.sync_guide_options_body, "OPTIONS"),
    /* JADX INFO: Fake field, exist only in values array */
    EF39(R.string.whats_new_copy_body, "COPY"),
    /* JADX INFO: Fake field, exist only in values array */
    EF53(R.string.sync_guide_not_saved_body, "NOT_SAVED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF67(R.string.sync_guide_backup_body, "BACKUP");

    public static final /* synthetic */ ws4 v;
    public final int q;
    public final int t;

    static {
        v = new ws4(h66VarArr);
    }

    public h66(int i, String str) {
        super(str, i);
        this.q = i;
        this.t = i;
    }

    public static h66 valueOf(String str) {
        return (h66) Enum.valueOf(h66.class, str);
    }

    public static h66[] values() {
        return (h66[]) u.clone();
    }
}
