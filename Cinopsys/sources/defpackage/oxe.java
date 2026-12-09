package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class oxe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ bze y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oxe(bze bzeVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = bzeVar;
    }

    private final Object z(Object obj) {
        Object value;
        k3b k3bVar = (k3b) this.x;
        d26.N(obj);
        String str = (String) k3bVar.q;
        int iIntValue = ((Number) k3bVar.t).intValue();
        n5g n5gVar = this.y.W;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, str, iIntValue, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -49153, -1, 67108863)));
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((oxe) v((ja3) obj2, (k3b) obj)).x(woiVar);
                break;
            case 1:
                ((oxe) v((ja3) obj2, (List) obj)).x(woiVar);
                break;
            case 2:
                ((oxe) v((ja3) obj2, (Map) obj)).x(woiVar);
                break;
            case 3:
                ((oxe) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
            case 4:
                ((oxe) v((ja3) obj2, (iji) obj)).x(woiVar);
                break;
            case 5:
                ((oxe) v((ja3) obj2, (cea) obj)).x(woiVar);
                break;
            case 6:
                ((oxe) v((ja3) obj2, (Map) obj)).x(woiVar);
                break;
            case 7:
                ((oxe) v((ja3) obj2, (uh9) obj)).x(woiVar);
                break;
            case 8:
                ((oxe) v((ja3) obj2, (hc3) obj)).x(woiVar);
                break;
            case 9:
                ((oxe) v((ja3) obj2, (Double) obj)).x(woiVar);
                break;
            case 10:
                ((oxe) v((ja3) obj2, (k3b) obj)).x(woiVar);
                break;
            default:
                ((oxe) v((ja3) obj2, (cea) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        bze bzeVar = this.y;
        switch (b) {
            case 0:
                oxe oxeVar = new oxe(bzeVar, ja3Var, (byte) 0);
                oxeVar.x = obj;
                return oxeVar;
            case 1:
                oxe oxeVar2 = new oxe(bzeVar, ja3Var, (byte) 1);
                oxeVar2.x = obj;
                return oxeVar2;
            case 2:
                oxe oxeVar3 = new oxe(bzeVar, ja3Var, (byte) 2);
                oxeVar3.x = obj;
                return oxeVar3;
            case 3:
                oxe oxeVar4 = new oxe(bzeVar, ja3Var, (byte) 3);
                oxeVar4.x = obj;
                return oxeVar4;
            case 4:
                oxe oxeVar5 = new oxe(bzeVar, ja3Var, (byte) 4);
                oxeVar5.x = obj;
                return oxeVar5;
            case 5:
                oxe oxeVar6 = new oxe(bzeVar, ja3Var, (byte) 5);
                oxeVar6.x = obj;
                return oxeVar6;
            case 6:
                oxe oxeVar7 = new oxe(bzeVar, ja3Var, (byte) 6);
                oxeVar7.x = obj;
                return oxeVar7;
            case 7:
                oxe oxeVar8 = new oxe(bzeVar, ja3Var, (byte) 7);
                oxeVar8.x = obj;
                return oxeVar8;
            case 8:
                oxe oxeVar9 = new oxe(bzeVar, ja3Var, (byte) 8);
                oxeVar9.x = obj;
                return oxeVar9;
            case 9:
                oxe oxeVar10 = new oxe(bzeVar, ja3Var, (byte) 9);
                oxeVar10.x = obj;
                return oxeVar10;
            case 10:
                oxe oxeVar11 = new oxe(bzeVar, ja3Var, (byte) 10);
                oxeVar11.x = obj;
                return oxeVar11;
            default:
                oxe oxeVar12 = new oxe(bzeVar, ja3Var, (byte) 11);
                oxeVar12.x = obj;
                return oxeVar12;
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
        nxe nxeVar;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        Object value8;
        Object value9;
        byte b = this.w;
        wh9 wh9Var = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        woi woiVar = woi.a;
        bze bzeVar = this.y;
        switch (b) {
            case 0:
                k3b k3bVar = (k3b) this.x;
                d26.N(obj);
                wv0 wv0Var = (wv0) k3bVar.q;
                boolean zBooleanValue = ((Boolean) k3bVar.t).booleanValue();
                gw0 gw0Var = bzeVar.e;
                n5g n5gVar = bzeVar.W;
                while (true) {
                    Object value10 = n5gVar.getValue();
                    Set set = gw0.b;
                    boolean zB = gw0Var.b(wv0Var, ty1.z, wh9Var);
                    boolean zB2 = gw0Var.b(wv0Var, ty1.l0, wh9Var);
                    boolean zB3 = gw0Var.b(wv0Var, ty1.s0, wh9Var);
                    boolean zB4 = gw0Var.b(wv0Var, ty1.T, wh9Var);
                    boolean zB5 = gw0Var.b(wv0Var, ty1.E, wh9Var);
                    wh9 wh9Var2 = wh9.u;
                    ty1 ty1Var = ty1.Y;
                    boolean zB6 = gw0Var.b(wv0Var, ty1Var, wh9Var2);
                    boolean zB7 = gw0Var.b(wv0Var, ty1.W, wh9Var2);
                    boolean zG = gw0Var.g(wv0Var, zBooleanValue);
                    boolean zB8 = gw0Var.b(wv0Var, ty1.u, wh9Var);
                    List list = kfa.r;
                    int iG0 = v7h.g0(wv0Var);
                    wh9 wh9Var3 = wh9.w;
                    if (n5gVar.i(value10, nxe.a((nxe) value10, false, false, null, null, wv0Var, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, zB, false, false, zB4, zB2, zB3, null, false, zB5, zB6, zB7, zG, zB8, iG0, gw0Var.b(wv0Var, ty1Var, wh9Var3), gw0Var.b(wv0Var, ty1.B, wh9Var3), false, false, false, false, null, -17, -1, -1, 65018079))) {
                        return woiVar;
                    }
                    wh9Var = null;
                }
                break;
            case 1:
                List list2 = (List) this.x;
                d26.N(obj);
                n5g n5gVar2 = bzeVar.W;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, list2, -1, -1, -1, 33554431)));
                return woiVar;
            case 2:
                Map map = (Map) this.x;
                d26.N(obj);
                n5g n5gVar3 = bzeVar.W;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, ayc.l0(map), null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -257, -1, 67108863)));
                return woiVar;
            case 3:
                String str = (String) this.x;
                d26.N(obj);
                n5g n5gVar4 = bzeVar.W;
                do {
                    value3 = n5gVar4.getValue();
                    nxeVar = (nxe) value3;
                } while (!n5gVar4.i(value3, nxe.a(nxeVar, false, false, null, null, null, str, null, null, null, null, null, null, false, false, 0, false, null, false, null, ayc.k0(bzeVar.Y(nxeVar.y)), ayc.k0(bzeVar.Y(nxeVar.z)), false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -50331681, -1, -1, 67108863)));
                return woiVar;
            case 4:
                iji ijiVar = (iji) this.x;
                d26.N(obj);
                boolean zBooleanValue2 = ((Boolean) ijiVar.q).booleanValue();
                boolean zBooleanValue3 = ((Boolean) ijiVar.t).booleanValue();
                boolean zBooleanValue4 = ((Boolean) ijiVar.u).booleanValue();
                n5g n5gVar5 = bzeVar.W;
                do {
                    value4 = n5gVar5.getValue();
                } while (!n5gVar5.i(value4, nxe.a((nxe) value4, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, zBooleanValue2, zBooleanValue3, zBooleanValue4, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -939524097, 67108863)));
                bzeVar.F0();
                return woiVar;
            case 5:
                cea ceaVar = (cea) this.x;
                d26.N(obj);
                n5g n5gVar6 = bzeVar.W;
                do {
                    value5 = n5gVar6.getValue();
                } while (!n5gVar6.i(value5, nxe.a((nxe) value5, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, ceaVar != null ? ceaVar.g : null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, Integer.MAX_VALUE, 67108863)));
                return woiVar;
            case 6:
                Map map2 = (Map) this.x;
                d26.N(obj);
                n5g n5gVar7 = bzeVar.W;
                do {
                    value6 = n5gVar7.getValue();
                } while (!n5gVar7.i(value6, nxe.a((nxe) value6, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, ayc.l0(map2), null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -65537, 67108863)));
                return woiVar;
            case 7:
                uh9 uh9Var = (uh9) this.x;
                d26.N(obj);
                n5g n5gVar8 = bzeVar.W;
                do {
                    value7 = n5gVar8.getValue();
                } while (!n5gVar8.i(value7, nxe.a((nxe) value7, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, uh9Var.a, uh9Var.b, uh9Var.i, false, false, false, uh9Var.c, uh9Var.d, false, uh9Var.e, uh9Var.f, null, uh9Var.g, uh9Var.h, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1006632961, -439, 67108863)));
                return woiVar;
            case 8:
                hc3 hc3Var = (hc3) this.x;
                d26.N(obj);
                cte cteVar = ((nxe) bzeVar.W.getValue()).d;
                if (cteVar != null && !o7g.j0(null, cteVar.r)) {
                    Integer numW = h7e.W(cteVar);
                    if (numW != null) {
                        int iIntValue = numW.intValue();
                        if (!bzeVar.Q) {
                            i53.A(hc3Var, null, null, new bye(bzeVar, iIntValue, objArr3 == true ? 1 : 0, (byte) 4), 3);
                        }
                        if (!bzeVar.R) {
                            i53.A(hc3Var, null, null, new bye(bzeVar, iIntValue, objArr2 == true ? 1 : 0, (byte) 5), 3);
                        }
                    }
                    String strP = h7e.P(cteVar);
                    if (strP != null && !bzeVar.S) {
                        i53.A(hc3Var, null, null, new sbe((byte) 13, (ja3) (objArr == true ? 1 : 0), (Object) bzeVar, (Object) strP), 3);
                    }
                }
                return woiVar;
            case 9:
                Double d = (Double) this.x;
                d26.N(obj);
                n5g n5gVar9 = bzeVar.W;
                do {
                    value8 = n5gVar9.getValue();
                } while (!n5gVar9.i(value8, nxe.a((nxe) value8, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, d, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -4097, -1, 67108863)));
                return woiVar;
            case 10:
                return z(obj);
            default:
                cea ceaVar2 = (cea) this.x;
                d26.N(obj);
                n5g n5gVar10 = bzeVar.W;
                do {
                    value9 = n5gVar10.getValue();
                } while (!n5gVar10.i(value9, nxe.a((nxe) value9, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, ceaVar2 != null ? ceaVar2.g : null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -262145, -1, 67108863)));
                return woiVar;
        }
    }
}
