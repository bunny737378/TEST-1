package defpackage;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 cu0[], still in use, count: 1, list:
  (r0v1 cu0[]) from 0x00db: CONSTRUCTOR (r0v1 cu0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:220) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class cu0 {
    t(bn1.O(9, 10, 11, 12, 13, 14, 16, 18, 19, 20, 21, 22)),
    /* JADX INFO: Fake field, exist only in values array */
    EF168(ql2.f1(bn1.O(1, 2, 3, 4, 5, 6, 7, 8, 17, 23), new u47(24, 43, 1))),
    /* JADX INFO: Fake field, exist only in values array */
    EF188(ql2.y1(new u47(44, 55, 1))),
    /* JADX INFO: Fake field, exist only in values array */
    EF208(ql2.y1(new u47(56, 59, 1)));

    public static final /* synthetic */ ws4 v;
    public final List q;

    static {
        v = new ws4(cu0VarArr);
    }

    public cu0(List list) {
        super(str, i);
        this.q = list;
    }

    public static cu0 valueOf(String str) {
        return (cu0) Enum.valueOf(cu0.class, str);
    }

    public static cu0[] values() {
        return (cu0[]) u.clone();
    }
}
