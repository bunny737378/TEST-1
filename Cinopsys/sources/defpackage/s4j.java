package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class s4j extends ojg implements gt5 {
    public int A;
    public int B;
    public byte C;
    public final /* synthetic */ w6j D;
    public final /* synthetic */ String E;
    public final /* synthetic */ Integer F;
    public final /* synthetic */ String G;
    public final /* synthetic */ Integer H;
    public final /* synthetic */ Boolean I;
    public final /* synthetic */ List J;
    public final /* synthetic */ ArrayList K;
    public final /* synthetic */ LinkedHashMap L;
    public final /* synthetic */ int M;
    public w6j w;
    public String x;
    public Iterator y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4j(w6j w6jVar, String str, Integer num, String str2, Integer num2, Boolean bool, List list, ArrayList arrayList, LinkedHashMap linkedHashMap, int i, ja3 ja3Var) {
        super(1, ja3Var);
        this.D = w6jVar;
        this.E = str;
        this.F = num;
        this.G = str2;
        this.H = num2;
        this.I = bool;
        this.J = list;
        this.K = arrayList;
        this.L = linkedHashMap;
        this.M = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((s4j) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new s4j(this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[LOOP:2: B:55:0x01b2->B:103:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[LOOP:3: B:29:0x00ed->B:107:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[LOOP:6: B:23:0x00b6->B:117:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x00a2 A[PHI: r3
      0x00a2: PHI (r3v4 s4j) = (r3v3 s4j), (r3v0 s4j) binds: [B:19:0x00a0, B:14:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:36:0x012b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0130  */
    /* JADX WARN: Code duplicated, block: B:41:0x0144  */
    /* JADX WARN: Code duplicated, block: B:47:0x0172 A[LOOP:5: B:45:0x016c->B:47:0x0172, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0180  */
    /* JADX WARN: Code duplicated, block: B:51:0x0195 A[DONT_INVERT, PHI: r0 r1 r3
      0x0195: PHI (r0v22 int) = (r0v19 int), (r0v19 int), (r0v23 int) binds: [B:48:0x017e, B:50:0x0193, B:10:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r1v15 int) = (r1v12 int), (r1v12 int), (r1v16 int) binds: [B:48:0x017e, B:50:0x0193, B:10:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r3v8 s4j) = (r3v7 s4j), (r3v7 s4j), (r3v0 s4j) binds: [B:48:0x017e, B:50:0x0193, B:10:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0197  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x020b  */
    /* JADX WARN: Code duplicated, block: B:69:0x022d  */
    /* JADX WARN: Code duplicated, block: B:70:0x022f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0239  */
    /* JADX WARN: Code duplicated, block: B:75:0x024d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0205 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ad, code lost:
    
        if (r0.p(r3.J, r3) != r13) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01aa, code lost:
    
        if (r2.r(r0, r3, r10) != r13) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01f2, code lost:
    
        if (r2.s(r4, r3, r10) != r13) goto L62;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0276 -> B:86:0x0278). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4j.x(java.lang.Object):java.lang.Object");
    }
}
