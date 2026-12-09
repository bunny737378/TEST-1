package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class oz9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ l0a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oz9(l0a l0aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = l0aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((oz9) v((ja3) obj2, (k3b) obj)).x(woiVar);
                break;
            case 1:
                ((oz9) v((ja3) obj2, (List) obj)).x(woiVar);
                break;
            case 2:
                ((oz9) v((ja3) obj2, (uh9) obj)).x(woiVar);
                break;
            case 3:
                ((oz9) v((ja3) obj2, (cea) obj)).x(woiVar);
                break;
            case 4:
                ((oz9) v((ja3) obj2, (Map) obj)).x(woiVar);
                break;
            case 5:
                ((oz9) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
            case 6:
                ((oz9) v((ja3) obj2, (iji) obj)).x(woiVar);
                break;
            case 7:
                ((oz9) v((ja3) obj2, (cea) obj)).x(woiVar);
                break;
            case 8:
                ((oz9) v((ja3) obj2, (uh9) obj)).x(woiVar);
                break;
            default:
                ((oz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        l0a l0aVar = this.y;
        switch (b) {
            case 0:
                oz9 oz9Var = new oz9(l0aVar, ja3Var, (byte) 0);
                oz9Var.x = obj;
                return oz9Var;
            case 1:
                oz9 oz9Var2 = new oz9(l0aVar, ja3Var, (byte) 1);
                oz9Var2.x = obj;
                return oz9Var2;
            case 2:
                oz9 oz9Var3 = new oz9(l0aVar, ja3Var, (byte) 2);
                oz9Var3.x = obj;
                return oz9Var3;
            case 3:
                oz9 oz9Var4 = new oz9(l0aVar, ja3Var, (byte) 3);
                oz9Var4.x = obj;
                return oz9Var4;
            case 4:
                oz9 oz9Var5 = new oz9(l0aVar, ja3Var, (byte) 4);
                oz9Var5.x = obj;
                return oz9Var5;
            case 5:
                oz9 oz9Var6 = new oz9(l0aVar, ja3Var, (byte) 5);
                oz9Var6.x = obj;
                return oz9Var6;
            case 6:
                oz9 oz9Var7 = new oz9(l0aVar, ja3Var, (byte) 6);
                oz9Var7.x = obj;
                return oz9Var7;
            case 7:
                oz9 oz9Var8 = new oz9(l0aVar, ja3Var, (byte) 7);
                oz9Var8.x = obj;
                return oz9Var8;
            case 8:
                oz9 oz9Var9 = new oz9(l0aVar, ja3Var, (byte) 8);
                oz9Var9.x = obj;
                return oz9Var9;
            default:
                oz9 oz9Var10 = new oz9(l0aVar, ja3Var, (byte) 9);
                oz9Var10.x = obj;
                return oz9Var10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        nz9 nz9Var;
        Object value6;
        Object value7;
        Object value8;
        byte b = this.w;
        wh9 wh9Var = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        l0a l0aVar = this.y;
        woi woiVar = woi.a;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                k3b k3bVar = (k3b) obj2;
                d26.N(obj);
                wv0 wv0Var = (wv0) k3bVar.q;
                boolean zBooleanValue = ((Boolean) k3bVar.t).booleanValue();
                gw0 gw0Var = l0aVar.d;
                n5g n5gVar = l0aVar.K;
                while (true) {
                    Object value9 = n5gVar.getValue();
                    Set set = gw0.b;
                    boolean zB = gw0Var.b(wv0Var, ty1.z, wh9Var);
                    boolean zB2 = gw0Var.b(wv0Var, ty1.l0, wh9Var);
                    boolean zB3 = gw0Var.b(wv0Var, ty1.s0, wh9Var);
                    boolean zB4 = gw0Var.b(wv0Var, ty1.T, wh9Var);
                    boolean zB5 = gw0Var.b(wv0Var, ty1.E, wh9Var);
                    wh9 wh9Var2 = wh9.t;
                    boolean zB6 = gw0Var.b(wv0Var, ty1.Y, wh9Var2);
                    boolean zB7 = gw0Var.b(wv0Var, ty1.W, wh9Var2);
                    boolean zG = gw0Var.g(wv0Var, zBooleanValue);
                    boolean zB8 = gw0Var.b(wv0Var, ty1.u, wh9Var);
                    List list = kfa.r;
                    if (!n5gVar.i(value9, nz9.a((nz9) value9, false, false, null, null, wv0Var, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, zB, false, false, zB4, zB2, zB3, null, false, zB5, zB6, zB7, zG, zB8, v7h.g0(wv0Var), false, false, false, false, null, -33, -1, 4064823))) {
                        wh9Var = null;
                    }
                    break;
                }
                break;
            case 1:
                List list2 = (List) obj2;
                d26.N(obj);
                n5g n5gVar2 = l0aVar.K;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, list2, -1, -1, 2097151)));
                break;
            case 2:
                uh9 uh9Var = (uh9) obj2;
                d26.N(obj);
                n5g n5gVar3 = l0aVar.K;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, uh9Var.a, uh9Var.b, uh9Var.i, false, false, false, false, uh9Var.g, uh9Var.h, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -6265, 4194303)));
                break;
            case 3:
                cea ceaVar = (cea) obj2;
                d26.N(obj);
                n5g n5gVar4 = l0aVar.K;
                do {
                    value3 = n5gVar4.getValue();
                } while (!n5gVar4.i(value3, nz9.a((nz9) value3, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, ceaVar != null ? ceaVar.g : null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1048577, 4194303)));
                break;
            case 4:
                Map map = (Map) obj2;
                d26.N(obj);
                n5g n5gVar5 = l0aVar.K;
                do {
                    value4 = n5gVar5.getValue();
                } while (!n5gVar5.i(value4, nz9.a((nz9) value4, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, e77.i(bjb.g(1, map), Boolean.TRUE), null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1025, 4194303)));
                break;
            case 5:
                String str = (String) obj2;
                d26.N(obj);
                n5g n5gVar6 = l0aVar.K;
                do {
                    value5 = n5gVar6.getValue();
                    nz9Var = (nz9) value5;
                } while (!n5gVar6.i(value5, nz9.a(nz9Var, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, ayc.k0(l0aVar.F(nz9Var.w)), ayc.k0(l0aVar.F(nz9Var.x)), false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, str, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -12582913, -1, 4194302)));
                break;
            case 6:
                iji ijiVar = (iji) obj2;
                d26.N(obj);
                boolean zBooleanValue2 = ((Boolean) ijiVar.q).booleanValue();
                boolean zBooleanValue3 = ((Boolean) ijiVar.t).booleanValue();
                boolean zBooleanValue4 = ((Boolean) ijiVar.u).booleanValue();
                n5g n5gVar7 = l0aVar.K;
                do {
                    value6 = n5gVar7.getValue();
                } while (!n5gVar7.i(value6, nz9.a((nz9) value6, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, zBooleanValue2, zBooleanValue3, zBooleanValue4, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -117440513, 4194303)));
                l0aVar.V();
                break;
            case 7:
                cea ceaVar2 = (cea) obj2;
                d26.N(obj);
                if (!l0aVar.B) {
                    n5g n5gVar8 = l0aVar.K;
                    do {
                        value7 = n5gVar8.getValue();
                    } while (!n5gVar8.i(value7, nz9.a((nz9) value7, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, ceaVar2 != null ? ceaVar2.g : null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1048577, 4194303)));
                }
                break;
            case 8:
                uh9 uh9Var2 = (uh9) obj2;
                d26.N(obj);
                if (!l0aVar.B) {
                    n5g n5gVar9 = l0aVar.K;
                    do {
                        value8 = n5gVar9.getValue();
                    } while (!n5gVar9.i(value8, nz9.a((nz9) value8, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, uh9Var2.a, uh9Var2.b, uh9Var2.i, false, false, false, uh9Var2.c, uh9Var2.g, uh9Var2.h, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -7289, 4194303)));
                }
                break;
            default:
                hc3 hc3Var = (hc3) obj2;
                d26.N(obj);
                nv9 nv9Var = ((nz9) l0aVar.K.getValue()).d;
                if (nv9Var != null) {
                    Integer numB = gk7.B(nv9Var);
                    byte b2 = 3;
                    if (numB != null) {
                        int iIntValue = numB.intValue();
                        if (!l0aVar.E) {
                            i53.A(hc3Var, null, null, new yz9(l0aVar, iIntValue, objArr2 == true ? 1 : 0, b2), 3);
                        }
                        if (!l0aVar.F) {
                            i53.A(hc3Var, null, null, new yz9(l0aVar, iIntValue, objArr == true ? 1 : 0, (byte) 4), 3);
                        }
                    }
                    String strS = gk7.s(nv9Var);
                    if (strS != null && !l0aVar.G) {
                        i53.A(hc3Var, null, null, new nq6((byte) 16, (ja3) null, l0aVar, strS), 3);
                    }
                }
                break;
        }
        return woiVar;
    }
}
