package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uc[], still in use, count: 1, list:
  (r0v1 uc[]) from 0x00a9: CONSTRUCTOR (r1v2 ws4) = (r0v1 uc[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:170) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class uc {
    v("pin"),
    w("rate"),
    x("list"),
    y("collect"),
    z("favourite"),
    A("check_in"),
    B("note"),
    C("hold"),
    D("drop"),
    E("hide"),
    F("comments"),
    G("links"),
    H("images");

    public static final pp6 t;
    public static final Map u;
    public final String q;

    static {
        Map mapSingletonMap;
        ws4 ws4Var = new ws4(ucVarArr);
        t = new pp6((byte) 22);
        int iQ = kk8.Q(rl2.t0(ws4Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            linkedHashMap.put(((uc) next).q, next);
        }
        uc ucVar = x;
        if (linkedHashMap.isEmpty()) {
            mapSingletonMap = Collections.singletonMap("lists", ucVar);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
            linkedHashMap2.put("lists", ucVar);
            mapSingletonMap = linkedHashMap2;
        }
        u = mapSingletonMap;
    }

    public uc(String str) {
        super(str, i);
        this.q = str;
    }

    public static uc valueOf(String str) {
        return (uc) Enum.valueOf(uc.class, str);
    }

    public static uc[] values() {
        return (uc[]) I.clone();
    }
}
