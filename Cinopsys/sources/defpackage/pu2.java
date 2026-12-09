package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pu2 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public final /* synthetic */ byte w;
    public Object x;
    public Object y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu2(xtd xtdVar, w73 w73Var, String str, itd itdVar, ogk ogkVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.C = xtdVar;
        this.D = w73Var;
        this.y = str;
        this.E = itdVar;
        this.F = ogkVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((pu2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((pu2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((pu2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((pu2) v((ja3) obj2, (List) obj)).x(woiVar);
            case 4:
                return ((pu2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((pu2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((pu2) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new pu2((cv2) this.E, ja3Var);
            case 1:
                pu2 pu2Var = new pu2((List) this.D, (vd6) this.E, (wh9) this.F, ja3Var);
                pu2Var.A = obj;
                return pu2Var;
            case 2:
                pu2 pu2Var2 = new pu2((k4a) this.E, (r4a) this.F, (gt5) this.y, ja3Var);
                pu2Var2.D = obj;
                return pu2Var2;
            case 3:
                pu2 pu2Var3 = new pu2((yec) this.F, ja3Var);
                pu2Var3.A = obj;
                return pu2Var3;
            case 4:
                pu2 pu2Var4 = new pu2((xtd) this.C, (w73) this.D, (String) this.y, (itd) this.E, (ogk) this.F, ja3Var);
                pu2Var4.B = obj;
                return pu2Var4;
            case 5:
                return new pu2((q8e) this.D, this.E, this.F, this.y, ja3Var, (byte) 5);
            default:
                return new pu2((q8e) this.D, this.E, this.F, this.y, ja3Var, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:256:0x072b  */
    /* JADX WARN: Code duplicated, block: B:259:0x0751  */
    /* JADX WARN: Code duplicated, block: B:262:0x0771  */
    /* JADX WARN: Code duplicated, block: B:265:0x077a  */
    /* JADX WARN: Code duplicated, block: B:268:0x078c  */
    /* JADX WARN: Code duplicated, block: B:273:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:276:0x07af  */
    /* JADX WARN: Code duplicated, block: B:277:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:280:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:282:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:284:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:287:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:293:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:295:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:298:0x081e  */
    /* JADX WARN: Code duplicated, block: B:301:0x0831  */
    /* JADX WARN: Code duplicated, block: B:304:0x0886  */
    /* JADX WARN: Code duplicated, block: B:308:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:349:0x07f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [ydi] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r3v13, types: [byte, t4a] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v63 */
    /* JADX WARN: Type inference failed for: r6v64 */
    /* JADX WARN: Type inference failed for: r6v65 */
    /* JADX WARN: Type inference failed for: r6v66 */
    /* JADX WARN: Type inference failed for: r6v67 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v48, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v50, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v68 */
    /* JADX WARN: Type inference failed for: r8v69 */
    /* JADX WARN: Type inference failed for: r8v70 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /* JADX WARN: Type inference failed for: r8v72 */
    /* JADX WARN: Type inference failed for: r8v73 */
    /* JADX WARN: Type inference failed for: r8v74 */
    /* JADX WARN: Type inference failed for: r8v75 */
    /* JADX WARN: Type inference failed for: r8v76 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:212:0x05f8 -> B:331:0x05fb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x0620 -> B:214:0x05fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:230:0x0637 -> B:214:0x05fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:259:0x0751 -> B:245:0x06a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0240 -> B:86:0x0245). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r147) {
        /*
            Method dump skipped, instruction units count: 2234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu2.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu2(k4a k4aVar, r4a r4aVar, gt5 gt5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.E = k4aVar;
        this.F = r4aVar;
        this.y = gt5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu2(yec yecVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.F = yecVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu2(cv2 cv2Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.E = cv2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pu2(q8e q8eVar, Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.D = q8eVar;
        this.E = obj;
        this.F = obj2;
        this.y = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu2(List list, vd6 vd6Var, wh9 wh9Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.D = list;
        this.E = vd6Var;
        this.F = wh9Var;
    }
}
