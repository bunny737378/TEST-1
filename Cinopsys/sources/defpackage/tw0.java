package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class tw0 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw0() {
        super(3, null);
        this.w = (byte) 0;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        sg5 sg5Var = (sg5) obj;
        Object[] objArr = (Object[]) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                tw0 tw0Var = new tw0(b2, ja3Var, (byte) 0);
                tw0Var.y = sg5Var;
                tw0Var.z = objArr;
                return tw0Var.x(woiVar);
            case 1:
                tw0 tw0Var2 = new tw0(b2, ja3Var, (byte) 1);
                tw0Var2.y = sg5Var;
                tw0Var2.z = objArr;
                return tw0Var2.x(woiVar);
            case 2:
                tw0 tw0Var3 = new tw0(b2, ja3Var, (byte) 2);
                tw0Var3.y = sg5Var;
                tw0Var3.z = objArr;
                return tw0Var3.x(woiVar);
            case 3:
                tw0 tw0Var4 = new tw0(b2, ja3Var, b2);
                tw0Var4.y = sg5Var;
                tw0Var4.z = objArr;
                return tw0Var4.x(woiVar);
            case 4:
                tw0 tw0Var5 = new tw0(b2, ja3Var, (byte) 4);
                tw0Var5.y = sg5Var;
                tw0Var5.z = objArr;
                return tw0Var5.x(woiVar);
            case 5:
                tw0 tw0Var6 = new tw0(b2, ja3Var, (byte) 5);
                tw0Var6.y = sg5Var;
                tw0Var6.z = objArr;
                return tw0Var6.x(woiVar);
            case 6:
                tw0 tw0Var7 = new tw0(b2, ja3Var, (byte) 6);
                tw0Var7.y = sg5Var;
                tw0Var7.z = objArr;
                return tw0Var7.x(woiVar);
            case 7:
                tw0 tw0Var8 = new tw0(b2, ja3Var, (byte) 7);
                tw0Var8.y = sg5Var;
                tw0Var8.z = objArr;
                return tw0Var8.x(woiVar);
            default:
                tw0 tw0Var9 = new tw0(b2, ja3Var, (byte) 8);
                tw0Var9.y = sg5Var;
                tw0Var9.z = objArr;
                return tw0Var9.x(woiVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [sg5] */
    /* JADX WARN: Type inference failed for: r0v9, types: [sg5] */
    /* JADX WARN: Type inference failed for: r2v0, types: [tp4] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.util.AbstractCollection, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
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
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Map map;
        byte b = this.w;
        int i = 0;
        ?? linkedHashSet = tp4.q;
        char c = 16;
        char c2 = 16;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object[] objArr = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List listE1 = ze0.e1((String[]) objArr);
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var.m(listE1, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var2 = this.y;
                Object[] objArr2 = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                k3b[] k3bVarArr = (k3b[]) objArr2;
                k3bVarArr.getClass();
                int length = k3bVarArr.length;
                if (length == 0) {
                    map = np4.q;
                } else if (length != 1) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(k3bVarArr.length));
                    jk8.Y(linkedHashMap, k3bVarArr);
                    map = linkedHashMap;
                } else {
                    k3b k3bVar = k3bVarArr[0];
                    k3bVar.getClass();
                    Map mapSingletonMap = Collections.singletonMap(k3bVar.q, k3bVar.t);
                    mapSingletonMap.getClass();
                    map = mapSingletonMap;
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var2.m(map, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                sg5 sg5Var3 = this.y;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var3.m(woiVar, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                sg5 sg5Var4 = this.y;
                Object[] objArr3 = this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ArrayList arrayList = new ArrayList();
                for (List list : (List[]) objArr3) {
                    vl2.x0(arrayList, list);
                }
                int iQ = kk8.Q(rl2.t0(arrayList, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    linkedHashMap2.put(((rb9) obj2).b, obj2);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var4.m(linkedHashMap2, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                sg5 sg5Var5 = this.y;
                Object[] objArr4 = this.z;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List listE2 = ze0.e1((t2e[]) objArr4);
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var5.m(listE2, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                sg5 sg5Var6 = this.y;
                Object[] objArr5 = this.z;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                deb debVarM0 = ayc.m0(ze0.M0((wv0[]) objArr5));
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var6.m(debVarM0, this) == jc3Var ? jc3Var : woiVar;
            case 6:
                sg5 sg5Var7 = this.y;
                Object[] objArr6 = this.z;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ArrayList arrayListU0 = rl2.u0(ze0.r0((List[]) objArr6));
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var7.m(arrayListU0, this) == jc3Var ? jc3Var : woiVar;
            case 7:
                ?? r0 = this.y;
                Object[] objArr7 = this.z;
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Iterator it = d9e.S(ze0.s0((List[]) objArr7), new h1e(c)).iterator();
                ?? A0 = linkedHashSet;
                if (it.hasNext()) {
                    m3j m3jVar = (m3j) it.next();
                    m3jVar.getClass();
                    iji ijiVar = new iji(m3jVar.a, Integer.valueOf(m3jVar.b), Integer.valueOf(m3jVar.c));
                    if (it.hasNext()) {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        linkedHashSet2.add(ijiVar);
                        while (it.hasNext()) {
                            m3j m3jVar2 = (m3j) it.next();
                            m3jVar2.getClass();
                            linkedHashSet2.add(new iji(m3jVar2.a, Integer.valueOf(m3jVar2.b), Integer.valueOf(m3jVar2.c)));
                        }
                        A0 = linkedHashSet2;
                    } else {
                        A0 = ual.a0(ijiVar);
                    }
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return r0.m(A0, this) == jc3Var ? jc3Var : woiVar;
            default:
                ?? r1 = this.y;
                Object[] objArr8 = this.z;
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Iterator it2 = d9e.S(ze0.s0((List[]) objArr8), new h1e(c2)).iterator();
                if (it2.hasNext()) {
                    b1f b1fVar = (b1f) it2.next();
                    b1fVar.getClass();
                    k3b k3bVar2 = new k3b(b1fVar.a, Integer.valueOf(b1fVar.b));
                    if (it2.hasNext()) {
                        linkedHashSet = new LinkedHashSet();
                        linkedHashSet.add(k3bVar2);
                        while (it2.hasNext()) {
                            b1f b1fVar2 = (b1f) it2.next();
                            b1fVar2.getClass();
                            linkedHashSet.add(new k3b(b1fVar2.a, Integer.valueOf(b1fVar2.b)));
                        }
                    } else {
                        linkedHashSet = ual.a0(k3bVar2);
                    }
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return r1.m(linkedHashSet, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tw0(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
