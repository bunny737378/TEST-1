package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class vib implements et5 {
    public final /* synthetic */ l8a q;
    public final /* synthetic */ int t;

    public vib(l8a l8aVar, int i) {
        this.q = l8aVar;
        this.t = i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.et5
    public final Object b() {
        Integer numValueOf;
        mx6 mx6Var;
        Object value;
        c8a c8aVar;
        wib wibVar;
        l8a l8aVar = this.q;
        n5g n5gVar = l8aVar.h;
        wib wibVar2 = ((c8a) n5gVar.getValue()).f;
        if (wibVar2 != null) {
            mx6 mx6Var2 = wibVar2.f;
            mx6 mx6Var3 = wibVar2.b;
            int i = this.t;
            uv4 uv4Var = (uv4) ql2.N0(i, mx6Var3);
            if (uv4Var != null) {
                mx6 mx6Var4 = uv4Var.c;
                dyg dygVar = (dyg) ql2.M0(mx6Var4);
                if (dygVar != null) {
                    numValueOf = Integer.valueOf(dygVar.a);
                } else {
                    int i2 = uv4Var.b.b;
                    Integer numValueOf2 = Integer.valueOf(i2);
                    if (!mx6Var2.contains(Integer.valueOf(i2))) {
                        numValueOf2 = null;
                    }
                    numValueOf = numValueOf2 == null ? (Integer) ql2.M0(mx6Var2) : numValueOf2;
                }
                while (true) {
                    Object value2 = n5gVar.getValue();
                    mx6Var = mx6Var4;
                    int i3 = i;
                    if (n5gVar.i(value2, c8a.a((c8a) value2, null, null, null, null, null, wib.a(wibVar2, null, false, Integer.valueOf(i), null, null, null, false, false, dvf.t, false, 1007), 0, 0, 223))) {
                        break;
                    }
                    i = i3;
                    mx6Var4 = mx6Var;
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : mx6Var) {
                        if (((dyg) obj).a == numValueOf.intValue()) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        arrayList2.add(Integer.valueOf(((dyg) obj2).b));
                    }
                    l8aVar.m(iIntValue, arrayList2);
                } else {
                    do {
                        value = n5gVar.getValue();
                        c8aVar = (c8a) value;
                        wibVar = c8aVar.f;
                    } while (!n5gVar.i(value, c8a.a(c8aVar, null, null, null, null, null, wibVar != null ? wib.a(wibVar, null, false, null, null, null, null, false, false, null, true, 2047) : null, 0, 0, 223)));
                }
            }
        }
        return woi.a;
    }
}
