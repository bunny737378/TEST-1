package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f8a extends ojg implements ut5 {
    public Object A;
    public l8a B;
    public String C;
    public yk0 D;
    public Collection E;
    public Iterator F;
    public byte G;
    public /* synthetic */ Object H;
    public final /* synthetic */ yk0 I;
    public final /* synthetic */ l8a J;
    public final /* synthetic */ w73 K;
    public final /* synthetic */ String L;
    public ArrayList w;
    public ArrayList x;
    public Map y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8a(yk0 yk0Var, w73 w73Var, ja3 ja3Var, l8a l8aVar, String str) {
        super(2, ja3Var);
        this.I = yk0Var;
        this.J = l8aVar;
        this.K = w73Var;
        this.L = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((f8a) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        f8a f8aVar = new f8a(this.I, this.K, ja3Var, this.J, this.L);
        f8aVar.H = obj;
        return f8aVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:108:0x0324  */
    /* JADX WARN: Code duplicated, block: B:123:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:126:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:128:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:131:0x040f A[LOOP:2: B:129:0x0409->B:131:0x040f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0423  */
    /* JADX WARN: Code duplicated, block: B:135:0x043a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0455 A[LOOP:3: B:136:0x044f->B:138:0x0455, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x0463  */
    /* JADX WARN: Code duplicated, block: B:142:0x046a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0479  */
    /* JADX WARN: Code duplicated, block: B:149:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:151:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:156:0x0510  */
    /* JADX WARN: Code duplicated, block: B:158:0x0520  */
    /* JADX WARN: Code duplicated, block: B:160:0x052a  */
    /* JADX WARN: Code duplicated, block: B:163:0x053a  */
    /* JADX WARN: Code duplicated, block: B:168:0x055c A[LOOP:7: B:167:0x055a->B:168:0x055c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:175:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:177:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:178:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:180:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:181:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:183:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:205:0x04a5 A[EDGE_INSN: B:205:0x04a5->B:147:0x04a5 BREAK  A[LOOP:1: B:124:0x03e1->B:146:0x047b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x04ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0588 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c9 A[LOOP:11: B:94:0x02c3->B:96:0x02c9, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0351, code lost:
    
        if (r5 == r13) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x025e, code lost:
    
        if (r0 != r13) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r5v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0351 -> B:111:0x0354). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r35) {
        /*
            Method dump skipped, instruction units count: 1537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8a.x(java.lang.Object):java.lang.Object");
    }
}
