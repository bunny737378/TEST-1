package defpackage;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ip8[], still in use, count: 1, list:
  (r0v1 ip8[]) from 0x0052: CONSTRUCTOR (r0v1 ip8[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:83) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class ip8 {
    t(bn1.O(skg.S, skg.T, skg.U, skg.V)),
    u(bn1.N(skg.W)),
    v(bn1.N(skg.X)),
    w(bn1.N(skg.Y));

    public static final /* synthetic */ ws4 y;
    public final List q;

    static {
        y = new ws4(ip8VarArr);
    }

    public ip8(List list) {
        super(str, i);
        this.q = list;
    }

    public static ip8 valueOf(String str) {
        return (ip8) Enum.valueOf(ip8.class, str);
    }

    public static ip8[] values() {
        return (ip8[]) x.clone();
    }

    public final boolean a(ku8 ku8Var, e99 e99Var) {
        ku8Var.getClass();
        e99Var.getClass();
        List<skg> list = this.q;
        if (list.isEmpty()) {
            return false;
        }
        for (skg skgVar : list) {
            if (!e77.i(gk7.O(ku8Var, skgVar), e99Var.a(skgVar))) {
                return true;
            }
        }
        return false;
    }
}
