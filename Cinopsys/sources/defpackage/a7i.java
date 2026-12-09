package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class a7i extends ojg implements ut5 {
    public ArrayList A;
    public Object B;
    public byte C;
    public /* synthetic */ Object D;
    public final /* synthetic */ gt5 E;
    public final /* synthetic */ LinkedHashSet F;
    public final /* synthetic */ ArrayList G;
    public final /* synthetic */ f7i H;
    public final /* synthetic */ m1d I;
    public final /* synthetic */ ut5 J;
    public final /* synthetic */ Set K;
    public final /* synthetic */ vt5 L;
    public final /* synthetic */ ut5 M;
    public Map w;
    public Object x;
    public Object y;
    public vt5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7i(gt5 gt5Var, LinkedHashSet linkedHashSet, ArrayList arrayList, f7i f7iVar, m1d m1dVar, ut5 ut5Var, Set set, vt5 vt5Var, ut5 ut5Var2, ja3 ja3Var) {
        super(2, ja3Var);
        this.E = gt5Var;
        this.F = linkedHashSet;
        this.G = arrayList;
        this.H = f7iVar;
        this.I = m1dVar;
        this.J = ut5Var;
        this.K = set;
        this.L = vt5Var;
        this.M = ut5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((a7i) v((ja3) obj2, (List) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        a7i a7iVar = new a7i(this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, ja3Var);
        a7iVar.D = obj;
        return a7iVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:24:0x00be->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00aa -> B:22:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00f0 -> B:31:0x00f3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a7i.x(java.lang.Object):java.lang.Object");
    }
}
