package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k9f {
    public final m6f a;

    public k9f(m6f m6fVar) {
        m6fVar.getClass();
        this.a = m6fVar;
    }

    public static List b(pbd pbdVar) {
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            if (list != null) {
                return list;
            }
        } else {
            int i = pbdVar.a;
            if (i != 404) {
                ds.r(bjb.n("Simkl episode list failed: ", i));
                return null;
            }
        }
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0097  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0105  */
    /* JADX WARN: Code duplicated, block: B:44:0x0145  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0091, code lost:
    
        r1 = r3;
        r3 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v5, types: [e4f, java.lang.String, k9f] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00fe -> B:67:0x01ce). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0145 -> B:45:0x0152). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(int r27, defpackage.la3 r28, java.lang.String r29) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9f.a(int, la3, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Serializable c(String str, la3 la3Var) {
        j9f j9fVar;
        kt4 kt4Var;
        k9f k9fVar = this;
        String str2 = str;
        if (la3Var instanceof j9f) {
            j9fVar = (j9f) la3Var;
            int i = j9fVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                j9fVar.z = i - Integer.MIN_VALUE;
            } else {
                j9fVar = new j9f(k9fVar, la3Var);
            }
        } else {
            j9fVar = new j9f(k9fVar, la3Var);
        }
        j9f j9fVar2 = j9fVar;
        Object objE = j9fVar2.x;
        int i2 = j9fVar2.z;
        String str3 = null;
        if (i2 == 0) {
            d26.N(objE);
            j9fVar2.v = str2;
            j9fVar2.w = k9fVar;
            j9fVar2.z = 1;
            bm2 bm2Var = k9fVar.a.a;
            objE = bm2Var.e(qo6.b, "tv/episodes/{id}", new sq3(str2, str3, (byte) 15), new s69(bm2Var, (byte) 28), j9fVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k9fVar = j9fVar2.w;
            str2 = j9fVar2.v;
            d26.N(objE);
        }
        String str4 = str2;
        k9fVar.getClass();
        List<o9f> listB = b((pbd) objE);
        ArrayList arrayList = new ArrayList();
        for (o9f o9fVar : listB) {
            Integer num = o9fVar.b;
            if (num != null) {
                int iIntValue = num.intValue();
                Integer num2 = o9fVar.a;
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    if (edg.x0(o9fVar.c, "special", true)) {
                        kt4Var = null;
                    } else {
                        kt4Var = new kt4(iIntValue, iIntValue2, o9fVar.d, dr4.q(o9fVar.e), null, new p9f(iIntValue, iIntValue2, null, str4, null));
                    }
                } else {
                    kt4Var = null;
                }
            } else {
                kt4Var = null;
            }
            if (kt4Var != null) {
                arrayList.add(kt4Var);
            }
        }
        return arrayList;
    }
}
