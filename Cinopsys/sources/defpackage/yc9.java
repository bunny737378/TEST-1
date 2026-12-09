package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yc9 extends ojg implements ut5 {
    public final /* synthetic */ List A;
    public final /* synthetic */ cd9 B;
    public final /* synthetic */ int C;
    public final /* synthetic */ String D;
    public final /* synthetic */ vt5 E;
    public final /* synthetic */ gt5 F;
    public Iterator w;
    public String x;
    public byte y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc9(List list, cd9 cd9Var, int i, String str, vt5 vt5Var, gt5 gt5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = list;
        this.B = cd9Var;
        this.C = i;
        this.D = str;
        this.E = vt5Var;
        this.F = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((yc9) v((ja3) obj2, (sg5) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        yc9 yc9Var = new yc9(this.A, this.B, this.C, this.D, this.E, this.F, ja3Var);
        yc9Var.z = obj;
        return yc9Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x009b A[Catch: Exception -> 0x00ac, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ac, blocks: (B:27:0x0097, B:29:0x009b), top: B:44:0x0097 }] */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0035: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:54), block:B:15:0x0035 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00aa -> B:17:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc9.x(java.lang.Object):java.lang.Object");
    }
}
