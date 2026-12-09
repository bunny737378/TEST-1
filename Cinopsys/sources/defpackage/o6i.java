package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o6i extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ f7i B;
    public final /* synthetic */ byte w;
    public f7i x;
    public Iterator y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o6i(f7i f7iVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = f7iVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = (List) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((o6i) v(ja3Var, list)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        f7i f7iVar = this.B;
        switch (b) {
            case 0:
                o6i o6iVar = new o6i(f7iVar, ja3Var, (byte) 0);
                o6iVar.A = obj;
                return o6iVar;
            case 1:
                o6i o6iVar2 = new o6i(f7iVar, ja3Var, (byte) 1);
                o6iVar2.A = obj;
                return o6iVar2;
            default:
                o6i o6iVar3 = new o6i(f7iVar, ja3Var, (byte) 2);
                o6iVar3.A = obj;
                return o6iVar3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x011a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[LOOP:0: B:14:0x0046->B:56:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[LOOP:1: B:30:0x00ae->B:60:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        if (r1.u(r0, r7) != r10) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a6, code lost:
    
        if (r1.z(r0, r7) != r10) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010c, code lost:
    
        if (r1.l(r0, r7) != r10) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0141, code lost:
    
        if (defpackage.mv9.G(r1, r1, r2, r3, r4, r0, r7, 32) == r10) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return r10;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0141 -> B:51:0x0145). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6i.x(java.lang.Object):java.lang.Object");
    }
}
