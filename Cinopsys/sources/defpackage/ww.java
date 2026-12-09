package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ww {
    public static final zk4 a = new zk4(new y5((byte) 24), (byte) 0);
    public static final zk4 b = new zk4(new za7((byte) 17), (byte) 0);

    /* JADX WARN: Code duplicated, block: B:101:0x0220 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:102:0x0222  */
    /* JADX WARN: Code duplicated, block: B:105:0x0246  */
    /* JADX WARN: Code duplicated, block: B:106:0x024c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0273  */
    /* JADX WARN: Code duplicated, block: B:111:0x027e  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    /* JADX WARN: Code duplicated, block: B:64:0x0131  */
    /* JADX WARN: Code duplicated, block: B:65:0x0133  */
    /* JADX WARN: Code duplicated, block: B:68:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x0150  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0171  */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:77:0x0179  */
    /* JADX WARN: Code duplicated, block: B:80:0x0194 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x0199  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:86:0x01be  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x01fc  */
    public static final void a(qnb qnbVar, et5 et5Var, rnb rnbVar, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        et5 et5Var2;
        int i4;
        rnb rnbVar2;
        int i5;
        int i6;
        boolean z;
        et5 et5Var3;
        rnb rnbVar3;
        f0d f0dVarW;
        et5 et5Var4;
        rnb rnbVar4;
        View view;
        w04 w04Var;
        String str;
        eh7 eh7Var;
        su5 su5VarB0;
        e4a e4aVarN;
        Object objT;
        Object obj;
        Object obj2;
        UUID uuid;
        boolean zBooleanValue;
        Object objT2;
        byte b2;
        String str2;
        w04 w04Var2;
        nnb nnbVar;
        int i7;
        byte b3;
        int i8;
        byte b4;
        boolean z2;
        Object objT3;
        byte b5;
        byte b6;
        boolean z3;
        Object objT4;
        byte b7;
        byte b8;
        int i9;
        Object obj3;
        boolean zI;
        Object obj4;
        boolean zI2;
        Object obj5;
        boolean zI3;
        Object obj6;
        int i10;
        qnb qnbVar2 = qnbVar;
        uu5Var.k0(-1772091631);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(qnbVar2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                et5Var2 = et5Var;
                i3 |= uu5Var.i(et5Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    rnbVar2 = rnbVar;
                    if (uu5Var.g(rnbVar2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i3 |= i10;
                }
                i6 = i3;
                if ((i6 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i6 & 1, z)) {
                    if (i11 != 0) {
                        et5Var4 = null;
                    } else {
                        et5Var4 = et5Var2;
                    }
                    if (i4 != 0) {
                        rnbVar4 = new rnb(31, false);
                    } else {
                        rnbVar4 = rnbVar2;
                    }
                    view = (View) uu5Var.k(st.f);
                    w04Var = (w04) uu5Var.k(x13.e);
                    str = (String) uu5Var.k(a);
                    eh7Var = (eh7) uu5Var.k(x13.j);
                    su5VarB0 = ayc.b0(uu5Var);
                    e4aVarN = tl8.N(cz2Var, uu5Var);
                    Object[] objArr = new Object[0];
                    objT = uu5Var.T();
                    obj = a13.a;
                    obj2 = objT;
                    if (objT == obj) {
                        Object y5Var = new y5((byte) 25);
                        uu5Var.t0(y5Var);
                        obj2 = y5Var;
                    }
                    uuid = (UUID) bf3.W(objArr, (et5) obj2, uu5Var, 48);
                    zBooleanValue = ((Boolean) uu5Var.k(b)).booleanValue();
                    objT2 = uu5Var.T();
                    if (objT2 == obj) {
                        b2 = 0;
                        str2 = str;
                        w04Var2 = w04Var;
                        nnb nnbVar2 = new nnb(et5Var4, rnbVar4, str2, view, w04Var2, qnbVar2, uuid, zBooleanValue);
                        qnbVar2 = qnbVar2;
                        nnbVar2.n(su5VarB0, new cz2(-297523940, true, new ow(nnbVar2, e4aVarN, b2)));
                        uu5Var.t0(nnbVar2);
                        objT2 = nnbVar2;
                    } else {
                        b2 = 0;
                        str2 = str;
                        w04Var2 = w04Var;
                    }
                    nnbVar = (nnb) objT2;
                    boolean zI4 = uu5Var.i(nnbVar);
                    i7 = i6 & 112;
                    if (i7 == 32) {
                        b3 = 1;
                    } else {
                        b3 = b2;
                    }
                    int i12 = (zI4 ? 1 : 0) | b3;
                    i8 = i6 & 896;
                    if (i8 == 256) {
                        b4 = 1;
                    } else {
                        b4 = b2;
                    }
                    z2 = (((i12 | b4) | (uu5Var.g(str2) ? 1 : 0)) == true ? 1 : 0) | (uu5Var.e(eh7Var.ordinal()) ? 1 : 0) | (uu5Var.g(w04Var2) ? 1 : 0);
                    objT3 = uu5Var.T();
                    if (z2 || objT3 == obj) {
                        objT3 = new t9((Object) nnbVar, (Object) et5Var4, (Object) rnbVar4, str2, (Object) eh7Var, (Object) w04Var2, (byte) 1);
                        uu5Var.t0(objT3);
                    }
                    jn4.c(nnbVar, (gt5) objT3, uu5Var);
                    boolean zI5 = uu5Var.i(nnbVar);
                    if (i7 == 32) {
                        b5 = 1;
                    } else {
                        b5 = b2;
                    }
                    int i13 = (zI5 ? 1 : 0) | b5;
                    if (i8 == 256) {
                        b6 = 1;
                    } else {
                        b6 = b2;
                    }
                    z3 = (((i13 | b6) | (uu5Var.g(str2) ? 1 : 0)) == true ? 1 : 0) | (uu5Var.e(eh7Var.ordinal()) ? 1 : 0) | (uu5Var.g(w04Var2) ? 1 : 0);
                    objT4 = uu5Var.T();
                    if (z3 || objT4 == obj) {
                        objT4 = new pw(nnbVar, et5Var4, rnbVar4, str2, eh7Var, w04Var2, (byte) 0);
                        uu5Var.t0(objT4);
                    }
                    jn4.p((et5) objT4, uu5Var);
                    boolean zI6 = uu5Var.i(nnbVar);
                    b7 = 14;
                    if ((i6 & 14) == 4) {
                        b8 = 1;
                    } else {
                        b8 = b2;
                    }
                    i9 = (zI6 ? 1 : 0) | b8;
                    Object objT5 = uu5Var.T();
                    obj3 = objT5;
                    if (i9 == 0 || objT5 == obj) {
                        Object zVar = new z(nnbVar, qnbVar2, b7);
                        uu5Var.t0(zVar);
                        obj3 = zVar;
                    }
                    jn4.c(qnbVar2, (gt5) obj3, uu5Var);
                    zI = uu5Var.i(nnbVar);
                    Object objT6 = uu5Var.T();
                    obj4 = objT6;
                    if (zI || objT6 == obj) {
                        Object a0Var = new a0(nnbVar, null, (byte) 4);
                        uu5Var.t0(a0Var);
                        obj4 = a0Var;
                    }
                    jn4.h((ut5) obj4, uu5Var, nnbVar);
                    zI2 = uu5Var.i(nnbVar);
                    Object objT7 = uu5Var.T();
                    obj5 = objT7;
                    if (zI2 || objT7 == obj) {
                        Object nwVar = new nw(nnbVar, (byte) 1);
                        uu5Var.t0(nwVar);
                        obj5 = nwVar;
                    }
                    sr9 sr9VarS = ayc.S(pr9.q, (gt5) obj5);
                    zI3 = uu5Var.i(nnbVar) | uu5Var.e(eh7Var.ordinal());
                    Object objT8 = uu5Var.T();
                    obj6 = objT8;
                    if (zI3 || objT8 == obj) {
                        Object rwVar = new rw(nnbVar, eh7Var, b2);
                        uu5Var.t0(rwVar);
                        obj6 = rwVar;
                    }
                    wa9 wa9Var = (wa9) obj6;
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarS);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9Var);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    uu5Var.r(true);
                    et5Var3 = et5Var4;
                    rnbVar3 = rnbVar4;
                } else {
                    uu5Var.b0();
                    et5Var3 = et5Var2;
                    rnbVar3 = rnbVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new qw(qnbVar2, et5Var3, rnbVar3, cz2Var, i, i2, (byte) 0);
                }
            }
            i3 |= 384;
            rnbVar2 = rnbVar;
            if ((i & 3072) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i3 |= i10;
            }
            i6 = i3;
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i6 & 1, z)) {
                if (i11 != 0) {
                    et5Var4 = null;
                } else {
                    et5Var4 = et5Var2;
                }
                if (i4 != 0) {
                    rnbVar4 = new rnb(31, false);
                } else {
                    rnbVar4 = rnbVar2;
                }
                view = (View) uu5Var.k(st.f);
                w04Var = (w04) uu5Var.k(x13.e);
                str = (String) uu5Var.k(a);
                eh7Var = (eh7) uu5Var.k(x13.j);
                su5VarB0 = ayc.b0(uu5Var);
                e4aVarN = tl8.N(cz2Var, uu5Var);
                Object[] objArr2 = new Object[0];
                objT = uu5Var.T();
                obj = a13.a;
                obj2 = objT;
                if (objT == obj) {
                    Object y5Var2 = new y5((byte) 25);
                    uu5Var.t0(y5Var2);
                    obj2 = y5Var2;
                }
                uuid = (UUID) bf3.W(objArr2, (et5) obj2, uu5Var, 48);
                zBooleanValue = ((Boolean) uu5Var.k(b)).booleanValue();
                objT2 = uu5Var.T();
                if (objT2 == obj) {
                    b2 = 0;
                    str2 = str;
                    w04Var2 = w04Var;
                    nnb nnbVar3 = new nnb(et5Var4, rnbVar4, str2, view, w04Var2, qnbVar2, uuid, zBooleanValue);
                    qnbVar2 = qnbVar2;
                    nnbVar3.n(su5VarB0, new cz2(-297523940, true, new ow(nnbVar3, e4aVarN, b2)));
                    uu5Var.t0(nnbVar3);
                    objT2 = nnbVar3;
                } else {
                    b2 = 0;
                    str2 = str;
                    w04Var2 = w04Var;
                }
                nnbVar = (nnb) objT2;
                boolean zI7 = uu5Var.i(nnbVar);
                i7 = i6 & 112;
                if (i7 == 32) {
                    b3 = 1;
                } else {
                    b3 = b2;
                }
                int i14 = (zI7 ? 1 : 0) | b3;
                i8 = i6 & 896;
                if (i8 == 256) {
                    b4 = 1;
                } else {
                    b4 = b2;
                }
                z2 = (((i14 | b4) | (uu5Var.g(str2) ? 1 : 0)) == true ? 1 : 0) | (uu5Var.e(eh7Var.ordinal()) ? 1 : 0) | (uu5Var.g(w04Var2) ? 1 : 0);
                objT3 = uu5Var.T();
                if (z2) {
                    objT3 = new t9((Object) nnbVar, (Object) et5Var4, (Object) rnbVar4, str2, (Object) eh7Var, (Object) w04Var2, (byte) 1);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = new t9((Object) nnbVar, (Object) et5Var4, (Object) rnbVar4, str2, (Object) eh7Var, (Object) w04Var2, (byte) 1);
                    uu5Var.t0(objT3);
                }
                jn4.c(nnbVar, (gt5) objT3, uu5Var);
                boolean zI8 = uu5Var.i(nnbVar);
                if (i7 == 32) {
                    b5 = 1;
                } else {
                    b5 = b2;
                }
                int i15 = (zI8 ? 1 : 0) | b5;
                if (i8 == 256) {
                    b6 = 1;
                } else {
                    b6 = b2;
                }
                z3 = (((i15 | b6) | (uu5Var.g(str2) ? 1 : 0)) == true ? 1 : 0) | (uu5Var.e(eh7Var.ordinal()) ? 1 : 0) | (uu5Var.g(w04Var2) ? 1 : 0);
                objT4 = uu5Var.T();
                if (z3) {
                    objT4 = new pw(nnbVar, et5Var4, rnbVar4, str2, eh7Var, w04Var2, (byte) 0);
                    uu5Var.t0(objT4);
                } else {
                    objT4 = new pw(nnbVar, et5Var4, rnbVar4, str2, eh7Var, w04Var2, (byte) 0);
                    uu5Var.t0(objT4);
                }
                jn4.p((et5) objT4, uu5Var);
                boolean zI9 = uu5Var.i(nnbVar);
                b7 = 14;
                if ((i6 & 14) == 4) {
                    b8 = 1;
                } else {
                    b8 = b2;
                }
                i9 = (zI9 ? 1 : 0) | b8;
                Object objT9 = uu5Var.T();
                obj3 = objT9;
                if (i9 == 0) {
                    Object zVar2 = new z(nnbVar, qnbVar2, b7);
                    uu5Var.t0(zVar2);
                    obj3 = zVar2;
                } else {
                    Object zVar3 = new z(nnbVar, qnbVar2, b7);
                    uu5Var.t0(zVar3);
                    obj3 = zVar3;
                }
                jn4.c(qnbVar2, (gt5) obj3, uu5Var);
                zI = uu5Var.i(nnbVar);
                Object objT10 = uu5Var.T();
                obj4 = objT10;
                if (zI) {
                    Object a0Var2 = new a0(nnbVar, null, (byte) 4);
                    uu5Var.t0(a0Var2);
                    obj4 = a0Var2;
                } else {
                    Object a0Var3 = new a0(nnbVar, null, (byte) 4);
                    uu5Var.t0(a0Var3);
                    obj4 = a0Var3;
                }
                jn4.h((ut5) obj4, uu5Var, nnbVar);
                zI2 = uu5Var.i(nnbVar);
                Object objT11 = uu5Var.T();
                obj5 = objT11;
                if (zI2) {
                    Object nwVar2 = new nw(nnbVar, (byte) 1);
                    uu5Var.t0(nwVar2);
                    obj5 = nwVar2;
                } else {
                    Object nwVar3 = new nw(nnbVar, (byte) 1);
                    uu5Var.t0(nwVar3);
                    obj5 = nwVar3;
                }
                sr9 sr9VarS2 = ayc.S(pr9.q, (gt5) obj5);
                zI3 = uu5Var.i(nnbVar) | uu5Var.e(eh7Var.ordinal());
                Object objT12 = uu5Var.T();
                obj6 = objT12;
                if (zI3) {
                    Object rwVar2 = new rw(nnbVar, eh7Var, b2);
                    uu5Var.t0(rwVar2);
                    obj6 = rwVar2;
                } else {
                    Object rwVar3 = new rw(nnbVar, eh7Var, b2);
                    uu5Var.t0(rwVar3);
                    obj6 = rwVar3;
                }
                wa9 wa9Var2 = (wa9) obj6;
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarS2);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9Var2);
                tl8.P(akd.x, uu5Var, scbVarM2);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1);
                uu5Var.r(true);
                et5Var3 = et5Var4;
                rnbVar3 = rnbVar4;
            } else {
                uu5Var.b0();
                et5Var3 = et5Var2;
                rnbVar3 = rnbVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new qw(qnbVar2, et5Var3, rnbVar3, cz2Var, i, i2, (byte) 0);
            }
        }
        i3 |= 48;
        et5Var2 = et5Var;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                rnbVar2 = rnbVar;
                if (uu5Var.g(rnbVar2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i3 |= i10;
            }
            i6 = i3;
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i6 & 1, z)) {
                if (i11 != 0) {
                    et5Var4 = null;
                } else {
                    et5Var4 = et5Var2;
                }
                if (i4 != 0) {
                    rnbVar4 = new rnb(31, false);
                } else {
                    rnbVar4 = rnbVar2;
                }
                view = (View) uu5Var.k(st.f);
                w04Var = (w04) uu5Var.k(x13.e);
                str = (String) uu5Var.k(a);
                eh7Var = (eh7) uu5Var.k(x13.j);
                su5VarB0 = ayc.b0(uu5Var);
                e4aVarN = tl8.N(cz2Var, uu5Var);
                Object[] objArr3 = new Object[0];
                objT = uu5Var.T();
                obj = a13.a;
                obj2 = objT;
                if (objT == obj) {
                    Object y5Var3 = new y5((byte) 25);
                    uu5Var.t0(y5Var3);
                    obj2 = y5Var3;
                }
                uuid = (UUID) bf3.W(objArr3, (et5) obj2, uu5Var, 48);
                zBooleanValue = ((Boolean) uu5Var.k(b)).booleanValue();
                objT2 = uu5Var.T();
                if (objT2 == obj) {
                    b2 = 0;
                    str2 = str;
                    w04Var2 = w04Var;
                    nnb nnbVar4 = new nnb(et5Var4, rnbVar4, str2, view, w04Var2, qnbVar2, uuid, zBooleanValue);
                    qnbVar2 = qnbVar2;
                    nnbVar4.n(su5VarB0, new cz2(-297523940, true, new ow(nnbVar4, e4aVarN, b2)));
                    uu5Var.t0(nnbVar4);
                    objT2 = nnbVar4;
                } else {
                    b2 = 0;
                    str2 = str;
                    w04Var2 = w04Var;
                }
                nnbVar = (nnb) objT2;
                boolean zI10 = uu5Var.i(nnbVar);
                i7 = i6 & 112;
                if (i7 == 32) {
                    b3 = 1;
                } else {
                    b3 = b2;
                }
                int i16 = (zI10 ? 1 : 0) | b3;
                i8 = i6 & 896;
                if (i8 == 256) {
                    b4 = 1;
                } else {
                    b4 = b2;
                }
                z2 = (((i16 | b4) | (uu5Var.g(str2) ? 1 : 0)) == true ? 1 : 0) | (uu5Var.e(eh7Var.ordinal()) ? 1 : 0) | (uu5Var.g(w04Var2) ? 1 : 0);
                objT3 = uu5Var.T();
                if (z2) {
                    objT3 = new t9((Object) nnbVar, (Object) et5Var4, (Object) rnbVar4, str2, (Object) eh7Var, (Object) w04Var2, (byte) 1);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = new t9((Object) nnbVar, (Object) et5Var4, (Object) rnbVar4, str2, (Object) eh7Var, (Object) w04Var2, (byte) 1);
                    uu5Var.t0(objT3);
                }
                jn4.c(nnbVar, (gt5) objT3, uu5Var);
                boolean zI11 = uu5Var.i(nnbVar);
                if (i7 == 32) {
                    b5 = 1;
                } else {
                    b5 = b2;
                }
                int i17 = (zI11 ? 1 : 0) | b5;
                if (i8 == 256) {
                    b6 = 1;
                } else {
                    b6 = b2;
                }
                z3 = (((i17 | b6) | (uu5Var.g(str2) ? 1 : 0)) == true ? 1 : 0) | (uu5Var.e(eh7Var.ordinal()) ? 1 : 0) | (uu5Var.g(w04Var2) ? 1 : 0);
                objT4 = uu5Var.T();
                if (z3) {
                    objT4 = new pw(nnbVar, et5Var4, rnbVar4, str2, eh7Var, w04Var2, (byte) 0);
                    uu5Var.t0(objT4);
                } else {
                    objT4 = new pw(nnbVar, et5Var4, rnbVar4, str2, eh7Var, w04Var2, (byte) 0);
                    uu5Var.t0(objT4);
                }
                jn4.p((et5) objT4, uu5Var);
                boolean zI12 = uu5Var.i(nnbVar);
                b7 = 14;
                if ((i6 & 14) == 4) {
                    b8 = 1;
                } else {
                    b8 = b2;
                }
                i9 = (zI12 ? 1 : 0) | b8;
                Object objT13 = uu5Var.T();
                obj3 = objT13;
                if (i9 == 0) {
                    Object zVar4 = new z(nnbVar, qnbVar2, b7);
                    uu5Var.t0(zVar4);
                    obj3 = zVar4;
                } else {
                    Object zVar5 = new z(nnbVar, qnbVar2, b7);
                    uu5Var.t0(zVar5);
                    obj3 = zVar5;
                }
                jn4.c(qnbVar2, (gt5) obj3, uu5Var);
                zI = uu5Var.i(nnbVar);
                Object objT14 = uu5Var.T();
                obj4 = objT14;
                if (zI) {
                    Object a0Var4 = new a0(nnbVar, null, (byte) 4);
                    uu5Var.t0(a0Var4);
                    obj4 = a0Var4;
                } else {
                    Object a0Var5 = new a0(nnbVar, null, (byte) 4);
                    uu5Var.t0(a0Var5);
                    obj4 = a0Var5;
                }
                jn4.h((ut5) obj4, uu5Var, nnbVar);
                zI2 = uu5Var.i(nnbVar);
                Object objT15 = uu5Var.T();
                obj5 = objT15;
                if (zI2) {
                    Object nwVar4 = new nw(nnbVar, (byte) 1);
                    uu5Var.t0(nwVar4);
                    obj5 = nwVar4;
                } else {
                    Object nwVar5 = new nw(nnbVar, (byte) 1);
                    uu5Var.t0(nwVar5);
                    obj5 = nwVar5;
                }
                sr9 sr9VarS3 = ayc.S(pr9.q, (gt5) obj5);
                zI3 = uu5Var.i(nnbVar) | uu5Var.e(eh7Var.ordinal());
                Object objT16 = uu5Var.T();
                obj6 = objT16;
                if (zI3) {
                    Object rwVar4 = new rw(nnbVar, eh7Var, b2);
                    uu5Var.t0(rwVar4);
                    obj6 = rwVar4;
                } else {
                    Object rwVar5 = new rw(nnbVar, eh7Var, b2);
                    uu5Var.t0(rwVar5);
                    obj6 = rwVar5;
                }
                wa9 wa9Var3 = (wa9) obj6;
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarS3);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9Var3);
                tl8.P(akd.x, uu5Var, scbVarM3);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF2);
                uu5Var.r(true);
                et5Var3 = et5Var4;
                rnbVar3 = rnbVar4;
            } else {
                uu5Var.b0();
                et5Var3 = et5Var2;
                rnbVar3 = rnbVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new qw(qnbVar2, et5Var3, rnbVar3, cz2Var, i, i2, (byte) 0);
            }
        }
        i3 |= 384;
        rnbVar2 = rnbVar;
        if ((i & 3072) == 0) {
            if (uu5Var.i(cz2Var)) {
                i10 = 2048;
            } else {
                i10 = 1024;
            }
            i3 |= i10;
        }
        i6 = i3;
        if ((i6 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i6 & 1, z)) {
            if (i11 != 0) {
                et5Var4 = null;
            } else {
                et5Var4 = et5Var2;
            }
            if (i4 != 0) {
                rnbVar4 = new rnb(31, false);
            } else {
                rnbVar4 = rnbVar2;
            }
            view = (View) uu5Var.k(st.f);
            w04Var = (w04) uu5Var.k(x13.e);
            str = (String) uu5Var.k(a);
            eh7Var = (eh7) uu5Var.k(x13.j);
            su5VarB0 = ayc.b0(uu5Var);
            e4aVarN = tl8.N(cz2Var, uu5Var);
            Object[] objArr4 = new Object[0];
            objT = uu5Var.T();
            obj = a13.a;
            obj2 = objT;
            if (objT == obj) {
                Object y5Var4 = new y5((byte) 25);
                uu5Var.t0(y5Var4);
                obj2 = y5Var4;
            }
            uuid = (UUID) bf3.W(objArr4, (et5) obj2, uu5Var, 48);
            zBooleanValue = ((Boolean) uu5Var.k(b)).booleanValue();
            objT2 = uu5Var.T();
            if (objT2 == obj) {
                b2 = 0;
                str2 = str;
                w04Var2 = w04Var;
                nnb nnbVar5 = new nnb(et5Var4, rnbVar4, str2, view, w04Var2, qnbVar2, uuid, zBooleanValue);
                qnbVar2 = qnbVar2;
                nnbVar5.n(su5VarB0, new cz2(-297523940, true, new ow(nnbVar5, e4aVarN, b2)));
                uu5Var.t0(nnbVar5);
                objT2 = nnbVar5;
            } else {
                b2 = 0;
                str2 = str;
                w04Var2 = w04Var;
            }
            nnbVar = (nnb) objT2;
            boolean zI13 = uu5Var.i(nnbVar);
            i7 = i6 & 112;
            if (i7 == 32) {
                b3 = 1;
            } else {
                b3 = b2;
            }
            int i18 = (zI13 ? 1 : 0) | b3;
            i8 = i6 & 896;
            if (i8 == 256) {
                b4 = 1;
            } else {
                b4 = b2;
            }
            z2 = (((i18 | b4) | (uu5Var.g(str2) ? 1 : 0)) == true ? 1 : 0) | (uu5Var.e(eh7Var.ordinal()) ? 1 : 0) | (uu5Var.g(w04Var2) ? 1 : 0);
            objT3 = uu5Var.T();
            if (z2) {
                objT3 = new t9((Object) nnbVar, (Object) et5Var4, (Object) rnbVar4, str2, (Object) eh7Var, (Object) w04Var2, (byte) 1);
                uu5Var.t0(objT3);
            } else {
                objT3 = new t9((Object) nnbVar, (Object) et5Var4, (Object) rnbVar4, str2, (Object) eh7Var, (Object) w04Var2, (byte) 1);
                uu5Var.t0(objT3);
            }
            jn4.c(nnbVar, (gt5) objT3, uu5Var);
            boolean zI14 = uu5Var.i(nnbVar);
            if (i7 == 32) {
                b5 = 1;
            } else {
                b5 = b2;
            }
            int i19 = (zI14 ? 1 : 0) | b5;
            if (i8 == 256) {
                b6 = 1;
            } else {
                b6 = b2;
            }
            z3 = (((i19 | b6) | (uu5Var.g(str2) ? 1 : 0)) == true ? 1 : 0) | (uu5Var.e(eh7Var.ordinal()) ? 1 : 0) | (uu5Var.g(w04Var2) ? 1 : 0);
            objT4 = uu5Var.T();
            if (z3) {
                objT4 = new pw(nnbVar, et5Var4, rnbVar4, str2, eh7Var, w04Var2, (byte) 0);
                uu5Var.t0(objT4);
            } else {
                objT4 = new pw(nnbVar, et5Var4, rnbVar4, str2, eh7Var, w04Var2, (byte) 0);
                uu5Var.t0(objT4);
            }
            jn4.p((et5) objT4, uu5Var);
            boolean zI15 = uu5Var.i(nnbVar);
            b7 = 14;
            if ((i6 & 14) == 4) {
                b8 = 1;
            } else {
                b8 = b2;
            }
            i9 = (zI15 ? 1 : 0) | b8;
            Object objT17 = uu5Var.T();
            obj3 = objT17;
            if (i9 == 0) {
                Object zVar6 = new z(nnbVar, qnbVar2, b7);
                uu5Var.t0(zVar6);
                obj3 = zVar6;
            } else {
                Object zVar7 = new z(nnbVar, qnbVar2, b7);
                uu5Var.t0(zVar7);
                obj3 = zVar7;
            }
            jn4.c(qnbVar2, (gt5) obj3, uu5Var);
            zI = uu5Var.i(nnbVar);
            Object objT18 = uu5Var.T();
            obj4 = objT18;
            if (zI) {
                Object a0Var6 = new a0(nnbVar, null, (byte) 4);
                uu5Var.t0(a0Var6);
                obj4 = a0Var6;
            } else {
                Object a0Var7 = new a0(nnbVar, null, (byte) 4);
                uu5Var.t0(a0Var7);
                obj4 = a0Var7;
            }
            jn4.h((ut5) obj4, uu5Var, nnbVar);
            zI2 = uu5Var.i(nnbVar);
            Object objT19 = uu5Var.T();
            obj5 = objT19;
            if (zI2) {
                Object nwVar6 = new nw(nnbVar, (byte) 1);
                uu5Var.t0(nwVar6);
                obj5 = nwVar6;
            } else {
                Object nwVar7 = new nw(nnbVar, (byte) 1);
                uu5Var.t0(nwVar7);
                obj5 = nwVar7;
            }
            sr9 sr9VarS4 = ayc.S(pr9.q, (gt5) obj5);
            zI3 = uu5Var.i(nnbVar) | uu5Var.e(eh7Var.ordinal());
            Object objT110 = uu5Var.T();
            obj6 = objT110;
            if (zI3) {
                Object rwVar6 = new rw(nnbVar, eh7Var, b2);
                uu5Var.t0(rwVar6);
                obj6 = rwVar6;
            } else {
                Object rwVar7 = new rw(nnbVar, eh7Var, b2);
                uu5Var.t0(rwVar7);
                obj6 = rwVar7;
            }
            wa9 wa9Var4 = (wa9) obj6;
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarS4);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9Var4);
            tl8.P(akd.x, uu5Var, scbVarM4);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF3);
            uu5Var.r(true);
            et5Var3 = et5Var4;
            rnbVar3 = rnbVar4;
        } else {
            uu5Var.b0();
            et5Var3 = et5Var2;
            rnbVar3 = rnbVar2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qw(qnbVar2, et5Var3, rnbVar3, cz2Var, i, i2, (byte) 0);
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
