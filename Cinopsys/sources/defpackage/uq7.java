package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class uq7 extends ojg implements gt5 {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public final /* synthetic */ byte w;
    public Object x;
    public byte y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq7(ArrayList arrayList, p09 p09Var, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, m39 m39Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 2;
        this.z = arrayList;
        this.A = p09Var;
        this.x = arrayList2;
        this.B = arrayList3;
        this.C = arrayList4;
        this.D = m39Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((uq7) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new uq7((cr7) this.A, (LinkedHashMap) this.D, ja3Var);
            case 1:
                return new uq7((ep8) this.B, (cte) this.C, (ArrayList) this.D, ja3Var, (byte) 1);
            case 2:
                return new uq7((ArrayList) this.z, (p09) this.A, (ArrayList) this.x, (ArrayList) this.B, (ArrayList) this.C, (m39) this.D, ja3Var);
            case 3:
                return new uq7((p09) this.C, ja3Var);
            case 4:
                return new uq7((f7i) this.z, (ArrayList) this.A, (List) this.B, (Map) this.C, (LinkedHashMap) this.D, ja3Var);
            case 5:
                return new uq7((List) this.C, (f7i) this.D, ja3Var);
            case 6:
                return new uq7((List) this.A, (v2j) this.x, (String) this.B, (tza) this.C, (j1d) this.D, ja3Var);
            default:
                return new uq7((ArrayList) this.B, (w6j) this.C, (String) this.D, ja3Var, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:328:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:331:0x07df  */
    /* JADX WARN: Code duplicated, block: B:333:0x0830  */
    /* JADX WARN: Code duplicated, block: B:336:0x0836 A[LOOP:12: B:329:0x07d9->B:336:0x0836, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:391:0x0834 A[SYNTHETIC] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:328:0x07b7 -> B:329:0x07d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x022d -> B:73:0x01d8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r58) {
        /*
            Method dump skipped, instruction units count: 2150
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq7.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq7(p09 p09Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 3;
        this.C = p09Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq7(f7i f7iVar, ArrayList arrayList, List list, Map map, LinkedHashMap linkedHashMap, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 4;
        this.z = f7iVar;
        this.A = arrayList;
        this.B = list;
        this.C = map;
        this.D = linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uq7(Object obj, Object obj2, Serializable serializable, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.B = obj;
        this.C = obj2;
        this.D = serializable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq7(cr7 cr7Var, LinkedHashMap linkedHashMap, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 0;
        this.A = cr7Var;
        this.D = linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq7(List list, f7i f7iVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 5;
        this.C = list;
        this.D = f7iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq7(List list, v2j v2jVar, String str, tza tzaVar, j1d j1dVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 6;
        this.A = list;
        this.x = v2jVar;
        this.B = str;
        this.C = tzaVar;
        this.D = j1dVar;
    }
}
