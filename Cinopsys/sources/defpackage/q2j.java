package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class q2j extends ojg implements ut5 {
    public List A;
    public LinkedHashSet B;
    public List C;
    public LinkedHashSet D;
    public Set E;
    public Set F;
    public List G;
    public List H;
    public Set I;
    public Set J;
    public Iterator K;
    public String L;
    public ArrayList M;
    public tza N;
    public Object O;
    public j1d P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public long Y;
    public boolean Z;
    public byte a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ v2j c0;
    public final /* synthetic */ Set d0;
    public final /* synthetic */ Set e0;
    public final /* synthetic */ boolean f0;
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ xy6 i0;
    public Map w;
    public Map x;
    public LinkedHashMap y;
    public LinkedHashMap z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2j(v2j v2jVar, Set set, Set set2, boolean z, boolean z2, boolean z3, xy6 xy6Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.c0 = v2jVar;
        this.d0 = set;
        this.e0 = set2;
        this.f0 = z;
        this.g0 = z2;
        this.h0 = z3;
        this.i0 = xy6Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((q2j) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        q2j q2jVar = new q2j(this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, ja3Var);
        q2jVar.b0 = obj;
        return q2jVar;
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x053d: MOVE (r23 I:??[long, double]) = (r10 I:??[long, double]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x05ce: MOVE (r23 I:??[long, double]) = (r10 I:??[long, double]), block:B:63:0x05b9 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0527: MOVE (r32 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x05bb: MOVE (r32 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:63:0x05b9 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x052c: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x05c4: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:63:0x05b9 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x053f: MOVE (r11 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x05d0: MOVE (r11 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:63:0x05b9 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0aa8: MOVE (r50 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:100:0x0aa8 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0546: MOVE (r5 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:58:0x0545 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0aa6: MOVE (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:99:0x0a8a */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0b41: MOVE (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:106:0x0b29 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0536: MOVE (r2 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0538: MOVE (r21 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x053a: MOVE (r22 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x05cb: MOVE (r2 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:63:0x05b9 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x0a9a: MOVE (r1 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:99:0x0a8a */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x0b45: MOVE (r1 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:106:0x0b29 */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x0543: MOVE (r4 I:??[OBJECT, ARRAY]) = (r25 I:??[OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x05d2: MOVE (r4 I:??[OBJECT, ARRAY]) = (r25 I:??[OBJECT, ARRAY]), block:B:63:0x05b9 */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x052e: MOVE (r13 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 28, insn: 0x0a8c: MOVE (r7 I:??[OBJECT, ARRAY]) = (r28 I:??[OBJECT, ARRAY]), block:B:99:0x0a8a */
    /* JADX WARN: Not initialized variable reg: 28, insn: 0x0b35: MOVE (r7 I:??[OBJECT, ARRAY]) = (r28 I:??[OBJECT, ARRAY]), block:B:106:0x0b29 */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x0530: MOVE (r26 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x05bd: MOVE (r34 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:63:0x05b9 */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x0aa2: MOVE (r13 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:99:0x0a8a */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x0b37: MOVE (r35 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:106:0x0b29 */
    /* JADX WARN: Not initialized variable reg: 30, insn: 0x0a8e: MOVE (r35 I:??[OBJECT, ARRAY]) = (r30 I:??[OBJECT, ARRAY]), block:B:99:0x0a8a */
    /* JADX WARN: Not initialized variable reg: 30, insn: 0x0b39: MOVE (r36 I:??[OBJECT, ARRAY]) = (r30 I:??[OBJECT, ARRAY]), block:B:106:0x0b29 */
    /* JADX WARN: Not initialized variable reg: 31, insn: 0x0a90: MOVE (r36 I:??[OBJECT, ARRAY]) = (r31 I:??[OBJECT, ARRAY]), block:B:99:0x0a8a */
    /* JADX WARN: Not initialized variable reg: 31, insn: 0x0b2d: MOVE (r13 I:??[OBJECT, ARRAY]) = (r31 I:??[OBJECT, ARRAY]), block:B:106:0x0b29 */
    /* JADX WARN: Not initialized variable reg: 32, insn: 0x0aac: MOVE (r2 I:??[OBJECT, ARRAY]) = (r32 I:??[OBJECT, ARRAY]), block:B:100:0x0aa8 */
    /* JADX WARN: Not initialized variable reg: 33, insn: 0x0a9e: MOVE (r4 I:??[OBJECT, ARRAY]) = (r33 I:??[OBJECT, ARRAY]), block:B:99:0x0a8a */
    /* JADX WARN: Not initialized variable reg: 33, insn: 0x0b3b: MOVE (r37 I:??[OBJECT, ARRAY]) = (r33 I:??[OBJECT, ARRAY]), block:B:106:0x0b29 */
    /* JADX WARN: Not initialized variable reg: 34, insn: 0x0a92: MOVE (r37 I:??[OBJECT, ARRAY]) = (r34 I:??[OBJECT, ARRAY]), block:B:99:0x0a8a */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0542: MOVE (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x05d4: MOVE (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:63:0x05b9 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0a8a: MOVE (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:99:0x0a8a */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0b33: MOVE (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:106:0x0b29 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x053c: MOVE (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x05c9: MOVE (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:63:0x05b9 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0a9d: MOVE (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:99:0x0a8a */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0b29: MOVE (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:106:0x0b29 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0529: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:57:0x0522 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x05bf: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:63:0x05b9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1014:0x2529 -> B:1140:0x281c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1034:0x25ee -> B:1666:0x260d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1139:0x2804 -> B:1140:0x281c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1179:0x2918 -> B:1180:0x2950). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1200:0x2a24 -> B:1327:0x2a37). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1239:0x2b62 -> B:1387:0x2b78). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1257:0x2bce -> B:1244:0x2b93). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:337:0x13a1 -> B:747:0x1d7d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:415:0x157d -> B:747:0x1d7d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:450:0x16e7 -> B:451:0x16f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:613:0x1adb -> B:1315:0x1ae5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:643:0x1b6a -> B:747:0x1d7d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:746:0x1d65 -> B:747:0x1d7d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:784:0x1e5d -> B:752:0x1da5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:869:0x2155 -> B:1140:0x281c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:987:0x2443 -> B:1140:0x281c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 116481. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r55) {
        /*
            Method dump skipped, instruction units count: 11648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q2j.x(java.lang.Object):java.lang.Object");
    }
}
