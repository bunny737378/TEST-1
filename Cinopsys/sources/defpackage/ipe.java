package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ipe {
    public f30 A;
    public g30 B;
    public er4 b;
    public dh7 e;
    public final zj7 u;
    public final zj7 v;
    public final zj7 w;
    public final zj7 x;
    public final zj7 y;
    public txi z;
    public final f4b a = tl8.B(n4a.q);
    public final z23 c = new z23();
    public final long d = yr9.a();
    public long f = 0;
    public float g = 1.0f;
    public float h = 1.0f;
    public long i = v7h.I(0.5f, 0.5f);
    public long j = 0;
    public float k = 1.0f;
    public float l = 1.0f;
    public float m = 1.0f;
    public long n = 0;
    public long o = 0;
    public long p = v7h.I(0.5f, 0.5f);
    public float q = 1.0f;
    public float r = 1.0f;
    public long s = 0;
    public long t = v7h.I(0.5f, 0.5f);

    public ipe() {
        w9e w9eVar = new w9e((byte) 7);
        ip7 ip7Var = ip7.u;
        this.u = e77.H(ip7Var, w9eVar);
        this.v = e77.H(ip7Var, new w9e((byte) 8));
        this.w = e77.H(ip7Var, new w9e((byte) 9));
        this.x = e77.H(ip7Var, new w9e((byte) 10));
        this.y = e77.H(ip7Var, new w9e((byte) 11));
        new iqd((Object) this, (byte) 5);
    }

    public final n4a a() {
        return (n4a) this.a.getValue();
    }

    public final boolean b() {
        return a() == n4a.w;
    }

    public final boolean c() {
        return a() == n4a.t || a() == n4a.u || a() == n4a.v;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0141 A[PHI: r3 r8 r10 r12 r14 r16
      0x0141: PHI (r3v4 float) = (r3v2 float), (r3v5 float) binds: [B:36:0x013f, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r8v3 long) = (r8v1 long), (r8v4 long) binds: [B:36:0x013f, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r10v3 long) = (r10v1 long), (r10v4 long) binds: [B:36:0x013f, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r12v3 long) = (r12v1 long), (r12v4 long) binds: [B:36:0x013f, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r14v3 float) = (r14v1 float), (r14v4 float) binds: [B:36:0x013f, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r16v8 f4b) = (r16v6 f4b), (r16v9 f4b) binds: [B:36:0x013f, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0161 A[PHI: r3 r8 r10 r12 r14 r16
      0x0161: PHI (r3v6 float) = (r3v4 float), (r3v7 float) binds: [B:38:0x015f, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r8v5 long) = (r8v3 long), (r8v6 long) binds: [B:38:0x015f, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r10v5 long) = (r10v3 long), (r10v6 long) binds: [B:38:0x015f, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r12v5 long) = (r12v3 long), (r12v6 long) binds: [B:38:0x015f, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r14v5 float) = (r14v3 float), (r14v6 float) binds: [B:38:0x015f, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r16v10 f4b) = (r16v8 f4b), (r16v11 f4b) binds: [B:38:0x015f, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0181 A[PHI: r3 r8 r10 r12 r14 r16
      0x0181: PHI (r3v8 float) = (r3v6 float), (r3v9 float) binds: [B:40:0x017f, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r8v7 long) = (r8v5 long), (r8v8 long) binds: [B:40:0x017f, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r10v7 long) = (r10v5 long), (r10v8 long) binds: [B:40:0x017f, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r12v7 long) = (r12v5 long), (r12v8 long) binds: [B:40:0x017f, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r14v7 float) = (r14v5 float), (r14v8 float) binds: [B:40:0x017f, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r16v12 f4b) = (r16v10 f4b), (r16v13 f4b) binds: [B:40:0x017f, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x01a1 A[PHI: r3 r8 r10 r12 r14 r16
      0x01a1: PHI (r3v10 float) = (r3v8 float), (r3v12 float) binds: [B:42:0x019f, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r8v9 long) = (r8v7 long), (r8v10 long) binds: [B:42:0x019f, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r10v9 long) = (r10v7 long), (r10v10 long) binds: [B:42:0x019f, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r12v9 long) = (r12v7 long), (r12v10 long) binds: [B:42:0x019f, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r14v9 float) = (r14v7 float), (r14v10 float) binds: [B:42:0x019f, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r16v14 f4b) = (r16v12 f4b), (r16v15 f4b) binds: [B:42:0x019f, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01c7, code lost:
    
        if (defpackage.bv3.q(r2, r4) == r7) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.la3 r18) {
        /*
            Method dump skipped, instruction units count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ipe.d(la3):java.lang.Object");
    }
}
