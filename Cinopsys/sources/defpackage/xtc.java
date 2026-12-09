package defpackage;

import java.util.LinkedHashMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xtc[], still in use, count: 1, list:
  (r0v1 xtc[]) from 0x0082: CONSTRUCTOR (r1v2 ws4) = (r0v1 xtc[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:131) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class xtc {
    v("backend"),
    w("imdb"),
    x("mal"),
    y("metacritic"),
    z("rotten_tomatoes"),
    A("rotten_tomatoes_audience"),
    B("tmdb"),
    C("letterboxd"),
    D("trakt"),
    E("roger_ebert");

    public static final /* synthetic */ ws4 G;
    public static final hi2 t;
    public static final LinkedHashMap u;
    public final String q;

    static {
        ws4 ws4Var = new ws4(xtcVarArr);
        G = ws4Var;
        t = new hi2((byte) 24);
        int iQ = kk8.Q(rl2.t0(ws4Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            linkedHashMap.put(((xtc) next).q, next);
        }
        u = linkedHashMap;
    }

    public xtc(String str) {
        super(str, i);
        this.q = str;
    }

    public static xtc valueOf(String str) {
        return (xtc) Enum.valueOf(xtc.class, str);
    }

    public static xtc[] values() {
        return (xtc[]) F.clone();
    }
}
