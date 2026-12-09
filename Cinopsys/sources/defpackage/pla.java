package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class pla {
    public final u54 a;
    public final b13 b;
    public final sc4 c;
    public final bg2 d;
    public final u93 e;
    public final xw2 f;
    public String g;
    public int h;
    public String i;

    public pla(u54 u54Var, b13 b13Var, sc4 sc4Var, xw2 xw2Var) {
        bg2 bg2Var = new bg2((byte) 5);
        u93 u93Var = new u93();
        u93Var.a = null;
        this.a = u54Var;
        this.b = b13Var;
        this.c = sc4Var;
        this.d = bg2Var;
        this.e = u93Var;
        this.f = xw2Var;
    }

    public final synchronized ola a() {
        return (ola) this.e.b;
    }

    public final String b() {
        return (String) this.a.r.getValue();
    }

    public final synchronized void c() {
        String strY = this.a.y();
        if (strY == null) {
            return;
        }
        this.i = strY;
        this.c.a(new n0(this, (byte) 11), lz3.NONE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d A[Catch: all -> 0x008d, TryCatch #4 {, blocks: (B:23:0x0059, B:25:0x005d, B:26:0x005f, B:28:0x0075, B:31:0x0078, B:34:0x007b, B:27:0x0060), top: B:65:0x0059, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[Catch: all -> 0x008d, TRY_LEAVE, TryCatch #4 {, blocks: (B:23:0x0059, B:25:0x005d, B:26:0x005f, B:28:0x0075, B:31:0x0078, B:34:0x007b, B:27:0x0060), top: B:65:0x0059, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void d() {
        Long lN;
        long jLongValue;
        u54 u54Var;
        Long lValueOf;
        synchronized (this) {
            String str = this.i;
            if (str == null) {
                return;
            }
            int iIntValue = Integer.valueOf(this.h).intValue();
            b13 b13Var = this.b;
            Long lO = this.a.o();
            if (lO != null) {
                long jLongValue2 = lO.longValue();
                String strB = b();
                strB.getClass();
                if (b13Var.c(strB).exists()) {
                    try {
                        lValueOf = Long.valueOf(b13.b(v7b.t, str));
                    } catch (IOException unused) {
                        lValueOf = null;
                    }
                    if (lValueOf == null || lValueOf.longValue() != jLongValue2) {
                        lN = this.b.n(b(), str);
                        if (lN != null) {
                            jLongValue = lN.longValue();
                            synchronized (this) {
                                if (iIntValue == this.h) {
                                    u54Var = this.a;
                                    synchronized (u54Var) {
                                        try {
                                            u54Var.a.edit().putLong((String) u54Var.s.getValue(), jLongValue).apply();
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                } else {
                                    b13 b13Var2 = this.b;
                                    String strB2 = b();
                                    strB2.getClass();
                                    b13Var2.c(strB2).delete();
                                }
                            }
                        } else {
                            lN = null;
                        }
                        if (lN == null) {
                            return;
                        }
                    }
                } else {
                    lN = this.b.n(b(), str);
                    if (lN != null) {
                        jLongValue = lN.longValue();
                        synchronized (this) {
                            if (iIntValue == this.h) {
                                u54Var = this.a;
                                synchronized (u54Var) {
                                    u54Var.a.edit().putLong((String) u54Var.s.getValue(), jLongValue).apply();
                                }
                            } else {
                                b13 b13Var3 = this.b;
                                String strB3 = b();
                                strB3.getClass();
                                b13Var3.c(strB3).delete();
                            }
                        }
                    }
                    lN = null;
                    if (lN == null) {
                        return;
                    }
                }
            } else {
                lN = this.b.n(b(), str);
                if (lN != null) {
                    jLongValue = lN.longValue();
                    synchronized (this) {
                        if (iIntValue == this.h) {
                            u54Var = this.a;
                            synchronized (u54Var) {
                                u54Var.a.edit().putLong((String) u54Var.s.getValue(), jLongValue).apply();
                            }
                        } else {
                            b13 b13Var4 = this.b;
                            String strB4 = b();
                            strB4.getClass();
                            b13Var4.c(strB4).delete();
                        }
                    }
                } else {
                    lN = null;
                }
                if (lN == null) {
                    return;
                }
            }
            synchronized (this) {
                if (iIntValue == this.h && this.i == str) {
                    this.i = null;
                }
            }
        }
    }
}
