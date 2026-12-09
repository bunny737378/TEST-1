package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ec9 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public Iterator C;
    public boolean D;
    public byte E;
    public /* synthetic */ Object F;
    public final /* synthetic */ List G;
    public final /* synthetic */ cd9 H;
    public final /* synthetic */ int I;
    public final /* synthetic */ Map J;
    public final /* synthetic */ byte K;
    public final /* synthetic */ tb9 L;
    public ojg w;
    public Set x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ec9(int i, int i2, ja3 ja3Var, tb9 tb9Var, cd9 cd9Var, List list, Map map) {
        super(2, ja3Var);
        this.G = list;
        this.H = cd9Var;
        this.I = i;
        this.J = map;
        this.K = i2;
        this.L = tb9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ec9) v((ja3) obj2, (sg5) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        ec9 ec9Var = new ec9(this.I, this.K, ja3Var, this.L, this.H, this.G, this.J);
        ec9Var.F = obj;
        return ec9Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x015f  */
    /* JADX WARN: Code duplicated, block: B:35:0x01ac  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x01ac -> B:36:0x01b2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0235 -> B:46:0x0239). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 1014
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec9.x(java.lang.Object):java.lang.Object");
    }
}
