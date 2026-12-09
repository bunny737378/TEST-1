package defpackage;

import android.icu.text.SimpleDateFormat;
import android.icu.util.TimeZone;
import android.icu.util.ULocale;
import android.os.Parcel;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ztk implements sk9, a90, a1j, ix1, nd0, cla, tq4, am7 {
    public static volatile ztk u;
    public final /* synthetic */ byte q;
    public Object t;

    public ztk(byte[] bArr) {
        this.q = (byte) 18;
        if (tbh.a.get()) {
            throw new IllegalStateException(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
        }
        if (bArr.length != 32) {
            ds.i("Given public key's length is not 32.");
            throw null;
        }
        this.t = new au1(bArr.length, bArr);
        if (tl4.a != null) {
            return;
        }
        ds.r("Could not initialize Ed25519.");
        throw null;
    }

    public static ztk D(int i, int i2, boolean z) {
        return new ztk((Object) AccessibilityNodeInfo.CollectionItemInfo.obtain(i, 1, i2, 1, false, z), (byte) 1);
    }

    public static ztk J() {
        if (u == null) {
            synchronized (ztk.class) {
                if (u == null) {
                    u = new ztk((byte) 0);
                }
            }
        }
        return u;
    }

    public final my0 A() {
        return (my0) this.t;
    }

    public final int B() {
        return ((HttpURLConnection) this.t).getResponseCode();
    }

    public final boolean C(int i) {
        or4 or4Var;
        if (i < 0) {
            return false;
        }
        px6 px6Var = (px6) this.t;
        return i < px6Var.b && (or4Var = ((no7) px6Var.c(i).c).c) != null && ((bgd) or4Var.t) == bgd.F;
    }

    public final void E(char c, char c2) {
        while (c <= c2) {
            q(c);
            c = (char) (c + 1);
        }
    }

    public final void F(Integer num) {
        this.t = num;
    }

    public final void G(ap0 ap0Var) {
        this.t = ap0Var;
    }

    public final void H(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        long[] jArr;
        byte[] bArr3 = bArr;
        if (bArr3.length != 64) {
            throw new GeneralSecurityException("The length of the signature is not 64.");
        }
        byte[] bArr4 = ((au1) this.t).a;
        byte[] bArr5 = new byte[bArr4.length];
        System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length);
        if (bArr3.length == 64) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr3, 32, 64);
            int i = 31;
            while (i >= 0) {
                int i2 = bArrCopyOfRange[i] & 255;
                int i3 = d77.s0[i] & 255;
                if (i2 != i3) {
                    if (i2 >= i3) {
                        break;
                    }
                    MessageDigest messageDigest = (MessageDigest) uq4.b.a.c();
                    messageDigest.update(bArr3, 0, 32);
                    messageDigest.update(bArr5);
                    messageDigest.update(bArr2);
                    byte[] bArrDigest = messageDigest.digest();
                    long jI = d77.i(0, bArrDigest) & 2097151;
                    long j = (d77.j(2, bArrDigest) >> 5) & 2097151;
                    long jI2 = (d77.i(5, bArrDigest) >> 2) & 2097151;
                    long j2 = (d77.j(7, bArrDigest) >> 7) & 2097151;
                    long j3 = (d77.j(10, bArrDigest) >> 4) & 2097151;
                    long jI3 = (d77.i(13, bArrDigest) >> 1) & 2097151;
                    long j4 = (d77.j(15, bArrDigest) >> 6) & 2097151;
                    long jI4 = (d77.i(18, bArrDigest) >> 3) & 2097151;
                    long jI5 = d77.i(21, bArrDigest) & 2097151;
                    long j5 = (d77.j(23, bArrDigest) >> 5) & 2097151;
                    long jI6 = (d77.i(26, bArrDigest) >> 2) & 2097151;
                    long j6 = (d77.j(28, bArrDigest) >> 7) & 2097151;
                    long j7 = (d77.j(31, bArrDigest) >> 4) & 2097151;
                    long jI7 = (d77.i(34, bArrDigest) >> 1) & 2097151;
                    long j8 = (d77.j(36, bArrDigest) >> 6) & 2097151;
                    long jI8 = (d77.i(39, bArrDigest) >> 3) & 2097151;
                    long jI9 = d77.i(42, bArrDigest) & 2097151;
                    long j9 = (d77.j(44, bArrDigest) >> 5) & 2097151;
                    long jI10 = (d77.i(47, bArrDigest) >> 2) & 2097151;
                    long j10 = (d77.j(49, bArrDigest) >> 7) & 2097151;
                    long j11 = (d77.j(52, bArrDigest) >> 4) & 2097151;
                    long jI11 = (d77.i(55, bArrDigest) >> 1) & 2097151;
                    long j12 = (d77.j(57, bArrDigest) >> 6) & 2097151;
                    long j13 = d77.j(60, bArrDigest) >> 3;
                    long j14 = (j13 * 666643) + j6;
                    long j15 = (j13 * 470296) + j7;
                    long j16 = (j13 * 654183) + jI7;
                    long j17 = j8 - (j13 * 997805);
                    long j18 = (j13 * 136657) + jI8;
                    long j19 = jI9 - (j13 * 683901);
                    long j20 = (j12 * 666643) + jI6;
                    long j21 = (j12 * 470296) + j14;
                    long j22 = (j12 * 654183) + j15;
                    long j23 = (j12 * 136657) + j17;
                    long j24 = (jI11 * 666643) + j5;
                    long j25 = (jI11 * 470296) + j20;
                    long j26 = (jI11 * 654183) + j21;
                    long j27 = j22 - (jI11 * 997805);
                    long j28 = (jI11 * 136657) + (j16 - (j12 * 997805));
                    long j29 = j23 - (jI11 * 683901);
                    long j30 = (j11 * 666643) + jI5;
                    long j31 = (j11 * 470296) + j24;
                    long j32 = (j11 * 654183) + j25;
                    long j33 = j26 - (j11 * 997805);
                    long j34 = (j11 * 136657) + j27;
                    long j35 = j28 - (j11 * 683901);
                    long j36 = (j10 * 666643) + jI4;
                    long j37 = (j10 * 470296) + j30;
                    long j38 = (j10 * 654183) + j31;
                    long j39 = j32 - (j10 * 997805);
                    long j40 = (j10 * 136657) + j33;
                    long j41 = j34 - (j10 * 683901);
                    long j42 = (jI10 * 666643) + j4;
                    long j43 = (jI10 * 470296) + j36;
                    long j44 = (jI10 * 654183) + j37;
                    long j45 = j38 - (jI10 * 997805);
                    long j46 = (jI10 * 136657) + j39;
                    long j47 = j40 - (jI10 * 683901);
                    long j48 = (j42 + 1048576) >> 21;
                    long j49 = j43 + j48;
                    long j50 = j42 - (j48 << 21);
                    long j51 = (j44 + 1048576) >> 21;
                    long j52 = j45 + j51;
                    long j53 = j44 - (j51 << 21);
                    long j54 = (j46 + 1048576) >> 21;
                    long j55 = j47 + j54;
                    long j56 = j46 - (j54 << 21);
                    long j57 = (j41 + 1048576) >> 21;
                    long j58 = j35 + j57;
                    long j59 = j41 - (j57 << 21);
                    long j60 = (j29 + 1048576) >> 21;
                    long j61 = (j18 - (j12 * 683901)) + j60;
                    long j62 = j29 - (j60 << 21);
                    long j63 = (j19 + 1048576) >> 21;
                    long j64 = j9 + j63;
                    long j65 = j19 - (j63 << 21);
                    long j66 = (j49 + 1048576) >> 21;
                    long j67 = j53 + j66;
                    long j68 = j49 - (j66 << 21);
                    long j69 = (j52 + 1048576) >> 21;
                    long j70 = j56 + j69;
                    long j71 = j52 - (j69 << 21);
                    long j72 = (j55 + 1048576) >> 21;
                    long j73 = j59 + j72;
                    long j74 = j55 - (j72 << 21);
                    long j75 = (j58 + 1048576) >> 21;
                    long j76 = j62 + j75;
                    long j77 = j58 - (j75 << 21);
                    long j78 = (j61 + 1048576) >> 21;
                    long j79 = j65 + j78;
                    long j80 = j61 - (j78 << 21);
                    long j81 = (j64 * 666643) + jI3;
                    long j82 = (j64 * 470296) + j50;
                    long j83 = (j64 * 654183) + j68;
                    long j84 = j67 - (j64 * 997805);
                    long j85 = (j64 * 136657) + j71;
                    long j86 = j70 - (j64 * 683901);
                    long j87 = (j79 * 666643) + j3;
                    long j88 = (j79 * 470296) + j81;
                    long j89 = (j79 * 654183) + j82;
                    long j90 = j83 - (j79 * 997805);
                    long j91 = (j79 * 136657) + j84;
                    long j92 = j85 - (j79 * 683901);
                    long j93 = (j80 * 666643) + j2;
                    long j94 = (j80 * 470296) + j87;
                    long j95 = (j80 * 654183) + j88;
                    long j96 = (j80 * 136657) + j90;
                    long j97 = j91 - (j80 * 683901);
                    long j98 = (j76 * 666643) + jI2;
                    long j99 = (j76 * 470296) + j93;
                    long j100 = (j76 * 654183) + j94;
                    long j101 = (j76 * 136657) + (j89 - (j80 * 997805));
                    long j102 = (j77 * 666643) + j;
                    long j103 = (j77 * 470296) + j98;
                    long j104 = (j77 * 654183) + j99;
                    long j105 = j100 - (j77 * 997805);
                    long j106 = (j77 * 136657) + (j95 - (j76 * 997805));
                    long j107 = j101 - (j77 * 683901);
                    long j108 = (j73 * 666643) + jI;
                    long j109 = (j73 * 470296) + j102;
                    long j110 = (j73 * 654183) + j103;
                    long j111 = j104 - (j73 * 997805);
                    long j112 = (j73 * 136657) + j105;
                    long j113 = j106 - (j73 * 683901);
                    long j114 = (j108 + 1048576) >> 21;
                    long j115 = j109 + j114;
                    long j116 = j108 - (j114 << 21);
                    long j117 = (j110 + 1048576) >> 21;
                    long j118 = j111 + j117;
                    long j119 = j110 - (j117 << 21);
                    long j120 = (j112 + 1048576) >> 21;
                    long j121 = j113 + j120;
                    long j122 = j112 - (j120 << 21);
                    long j123 = (j107 + 1048576) >> 21;
                    long j124 = (j96 - (j76 * 683901)) + j123;
                    long j125 = j107 - (j123 << 21);
                    long j126 = (j97 + 1048576) >> 21;
                    long j127 = j92 + j126;
                    long j128 = j97 - (j126 << 21);
                    long j129 = (j86 + 1048576) >> 21;
                    long j130 = j74 + j129;
                    long j131 = j86 - (j129 << 21);
                    long j132 = (j115 + 1048576) >> 21;
                    long j133 = j119 + j132;
                    long j134 = j115 - (j132 << 21);
                    long j135 = (j118 + 1048576) >> 21;
                    long j136 = j122 + j135;
                    long j137 = j118 - (j135 << 21);
                    long j138 = (j121 + 1048576) >> 21;
                    long j139 = j125 + j138;
                    long j140 = j121 - (j138 << 21);
                    long j141 = (j124 + 1048576) >> 21;
                    long j142 = j128 + j141;
                    long j143 = j124 - (j141 << 21);
                    long j144 = (j127 + 1048576) >> 21;
                    long j145 = j131 + j144;
                    long j146 = j127 - (j144 << 21);
                    long j147 = (j130 + 1048576) >> 21;
                    long j148 = (j147 * 666643) + j116;
                    long j149 = (j147 * 136657) + j136;
                    long j150 = j148 >> 21;
                    long j151 = (j147 * 470296) + j134 + j150;
                    long j152 = j148 - (j150 << 21);
                    long j153 = j151 >> 21;
                    long j154 = (j147 * 654183) + j133 + j153;
                    long j155 = j151 - (j153 << 21);
                    long j156 = j154 >> 21;
                    long j157 = (j137 - (j147 * 997805)) + j156;
                    long j158 = j154 - (j156 << 21);
                    long j159 = j157 >> 21;
                    long j160 = j149 + j159;
                    long j161 = j157 - (j159 << 21);
                    long j162 = j160 >> 21;
                    long j163 = (j140 - (j147 * 683901)) + j162;
                    long j164 = j160 - (j162 << 21);
                    long j165 = j163 >> 21;
                    long j166 = j139 + j165;
                    long j167 = j163 - (j165 << 21);
                    long j168 = j166 >> 21;
                    long j169 = j143 + j168;
                    long j170 = j166 - (j168 << 21);
                    long j171 = j169 >> 21;
                    long j172 = j142 + j171;
                    long j173 = j169 - (j171 << 21);
                    long j174 = j172 >> 21;
                    long j175 = j146 + j174;
                    long j176 = j172 - (j174 << 21);
                    long j177 = j175 >> 21;
                    long j178 = j145 + j177;
                    long j179 = j175 - (j177 << 21);
                    long j180 = j178 >> 21;
                    long j181 = (j130 - (j147 << 21)) + j180;
                    long j182 = j178 - (j180 << 21);
                    long j183 = j181 >> 21;
                    long j184 = j181 - (j183 << 21);
                    long j185 = (666643 * j183) + j152;
                    long j186 = (654183 * j183) + j158;
                    long j187 = j161 - (997805 * j183);
                    long j188 = (136657 * j183) + j164;
                    long j189 = j167 - (j183 * 683901);
                    long j190 = j185 >> 21;
                    long j191 = (470296 * j183) + j155 + j190;
                    long j192 = j185 - (j190 << 21);
                    long j193 = j191 >> 21;
                    long j194 = j186 + j193;
                    long j195 = j191 - (j193 << 21);
                    long j196 = j194 >> 21;
                    long j197 = j187 + j196;
                    long j198 = j194 - (j196 << 21);
                    long j199 = j197 >> 21;
                    long j200 = j188 + j199;
                    long j201 = j197 - (j199 << 21);
                    long j202 = j200 >> 21;
                    long j203 = j189 + j202;
                    long j204 = j200 - (j202 << 21);
                    long j205 = j203 >> 21;
                    long j206 = j170 + j205;
                    long j207 = j203 - (j205 << 21);
                    long j208 = j206 >> 21;
                    long j209 = j173 + j208;
                    long j210 = j206 - (j208 << 21);
                    long j211 = j209 >> 21;
                    long j212 = j176 + j211;
                    long j213 = j209 - (j211 << 21);
                    long j214 = j212 >> 21;
                    long j215 = j179 + j214;
                    long j216 = j212 - (j214 << 21);
                    long j217 = j215 >> 21;
                    long j218 = j182 + j217;
                    long j219 = j215 - (j217 << 21);
                    long j220 = j218 >> 21;
                    long j221 = j184 + j220;
                    long j222 = j218 - (j220 << 21);
                    bArrDigest[0] = (byte) j192;
                    bArrDigest[1] = (byte) (j192 >> 8);
                    bArrDigest[2] = (byte) ((j192 >> 16) | (j195 << 5));
                    bArrDigest[3] = (byte) (j195 >> 3);
                    bArrDigest[4] = (byte) (j195 >> 11);
                    bArrDigest[5] = (byte) ((j195 >> 19) | (j198 << 2));
                    bArrDigest[6] = (byte) (j198 >> 6);
                    bArrDigest[7] = (byte) ((j198 >> 14) | (j201 << 7));
                    bArrDigest[8] = (byte) (j201 >> 1);
                    bArrDigest[9] = (byte) (j201 >> 9);
                    bArrDigest[10] = (byte) ((j201 >> 17) | (j204 << 4));
                    bArrDigest[11] = (byte) (j204 >> 4);
                    bArrDigest[12] = (byte) (j204 >> 12);
                    bArrDigest[13] = (byte) ((j204 >> 20) | (j207 << 1));
                    bArrDigest[14] = (byte) (j207 >> 7);
                    bArrDigest[15] = (byte) ((j207 >> 15) | (j210 << 6));
                    bArrDigest[16] = (byte) (j210 >> 2);
                    bArrDigest[17] = (byte) (j210 >> 10);
                    bArrDigest[18] = (byte) ((j210 >> 18) | (j213 << 3));
                    bArrDigest[19] = (byte) (j213 >> 5);
                    bArrDigest[20] = (byte) (j213 >> 13);
                    bArrDigest[21] = (byte) j216;
                    bArrDigest[22] = (byte) (j216 >> 8);
                    bArrDigest[23] = (byte) ((j216 >> 16) | (j219 << 5));
                    bArrDigest[24] = (byte) (j219 >> 3);
                    bArrDigest[25] = (byte) (j219 >> 11);
                    bArrDigest[26] = (byte) ((j219 >> 19) | (j222 << 2));
                    bArrDigest[27] = (byte) (j222 >> 6);
                    bArrDigest[28] = (byte) ((j222 >> 14) | (j221 << 7));
                    bArrDigest[29] = (byte) (j221 >> 1);
                    bArrDigest[30] = (byte) (j221 >> 9);
                    bArrDigest[31] = (byte) (j221 >> 17);
                    long[] jArr2 = new long[10];
                    long[] jArrD = dok.d(bArr5);
                    long[] jArr3 = new long[10];
                    jArr3[0] = 1;
                    long[] jArr4 = new long[10];
                    long[] jArr5 = new long[10];
                    long[] jArr6 = new long[10];
                    long[] jArr7 = new long[10];
                    long[] jArr8 = new long[10];
                    dok.i(jArr5, jArrD);
                    dok.e(jArr6, jArr5, tl4.a);
                    dok.j(jArr5, jArr5, jArr3);
                    dok.k(jArr6, jArr6, jArr3);
                    long[] jArr9 = new long[10];
                    dok.i(jArr9, jArr6);
                    dok.e(jArr9, jArr9, jArr6);
                    dok.i(jArr2, jArr9);
                    dok.e(jArr2, jArr2, jArr6);
                    dok.e(jArr2, jArr2, jArr5);
                    long[] jArr10 = new long[10];
                    long[] jArr11 = new long[10];
                    long[] jArr12 = new long[10];
                    dok.i(jArr10, jArr2);
                    dok.i(jArr11, jArr10);
                    dok.i(jArr11, jArr11);
                    dok.e(jArr11, jArr2, jArr11);
                    dok.e(jArr10, jArr10, jArr11);
                    dok.i(jArr10, jArr10);
                    dok.e(jArr10, jArr11, jArr10);
                    dok.i(jArr11, jArr10);
                    for (int i4 = 1; i4 < 5; i4++) {
                        dok.i(jArr11, jArr11);
                    }
                    dok.e(jArr10, jArr11, jArr10);
                    dok.i(jArr11, jArr10);
                    for (int i5 = 1; i5 < 10; i5++) {
                        dok.i(jArr11, jArr11);
                    }
                    dok.e(jArr11, jArr11, jArr10);
                    dok.i(jArr12, jArr11);
                    for (int i6 = 1; i6 < 20; i6++) {
                        dok.i(jArr12, jArr12);
                    }
                    dok.e(jArr11, jArr12, jArr11);
                    dok.i(jArr11, jArr11);
                    for (int i7 = 1; i7 < 10; i7++) {
                        dok.i(jArr11, jArr11);
                    }
                    dok.e(jArr10, jArr11, jArr10);
                    dok.i(jArr11, jArr10);
                    for (int i8 = 1; i8 < 50; i8++) {
                        dok.i(jArr11, jArr11);
                    }
                    dok.e(jArr11, jArr11, jArr10);
                    dok.i(jArr12, jArr11);
                    for (int i9 = 1; i9 < 100; i9++) {
                        dok.i(jArr12, jArr12);
                    }
                    dok.e(jArr11, jArr12, jArr11);
                    dok.i(jArr11, jArr11);
                    for (int i10 = 1; i10 < 50; i10++) {
                        dok.i(jArr11, jArr11);
                    }
                    dok.e(jArr10, jArr11, jArr10);
                    dok.i(jArr10, jArr10);
                    dok.i(jArr10, jArr10);
                    dok.e(jArr2, jArr10, jArr2);
                    dok.e(jArr2, jArr2, jArr9);
                    dok.e(jArr2, jArr2, jArr5);
                    dok.i(jArr7, jArr2);
                    dok.e(jArr7, jArr7, jArr6);
                    dok.j(jArr8, jArr7, jArr5);
                    if (d77.g(jArr8)) {
                        dok.k(jArr8, jArr7, jArr5);
                        if (d77.g(jArr8)) {
                            throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                        }
                        dok.e(jArr2, jArr2, tl4.c);
                    }
                    if (!d77.g(jArr2) && ((bArr5[31] & 255) >> 7) != 0) {
                        throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
                    }
                    int i11 = 255;
                    if ((dok.c(jArr2)[0] & 1) == ((bArr5[31] & 255) >> 7)) {
                        for (int i12 = 0; i12 < 10; i12++) {
                            jArr2[i12] = -jArr2[i12];
                        }
                    }
                    dok.e(jArr4, jArr2, jArrD);
                    byte b = 10;
                    sl4[] sl4VarArr = new sl4[8];
                    sl4VarArr[0] = new sl4(new oj8(new w1((Object) jArr2, (Object) jArrD, (Object) jArr3, (byte) 4), jArr4, b));
                    w1 w1Var = new w1((byte) 4);
                    long[] jArr13 = (long[]) w1Var.t;
                    long[] jArr14 = new long[10];
                    j27 j27Var = new j27(w1Var, jArr14, b);
                    long[] jArr15 = new long[10];
                    dok.i(jArr13, jArr2);
                    long[] jArr16 = (long[]) w1Var.v;
                    dok.i(jArr16, jArrD);
                    dok.i(jArr14, jArr3);
                    dok.k(jArr14, jArr14, jArr14);
                    long[] jArr17 = (long[]) w1Var.u;
                    dok.k(jArr17, jArr2, jArrD);
                    dok.i(jArr15, jArr17);
                    dok.k(jArr17, jArr16, jArr13);
                    dok.j(jArr16, jArr16, jArr13);
                    dok.j(jArr13, jArr15, jArr17);
                    dok.j(jArr14, jArr14, jArr16);
                    oj8 oj8Var = new oj8(j27Var);
                    for (int i13 = 1; i13 < 8; i13++) {
                        d77.b(j27Var, oj8Var, sl4VarArr[i13 - 1]);
                        sl4VarArr[i13] = new sl4(new oj8(j27Var));
                    }
                    byte[] bArrP = d77.p(bArrDigest);
                    byte[] bArrP2 = d77.p(bArrCopyOfRange);
                    j27 j27Var2 = new j27((byte) 10);
                    long[] jArr18 = (long[]) j27Var2.u;
                    w1 w1Var2 = (w1) j27Var2.t;
                    long[] jArr19 = (long[]) w1Var2.u;
                    long[] jArr20 = (long[]) w1Var2.v;
                    oj8 oj8Var2 = new oj8((byte) 10);
                    while (i11 >= 0 && bArrP[i11] == 0 && bArrP2[i11] == 0) {
                        i11--;
                    }
                    while (true) {
                        jArr = (long[]) w1Var2.t;
                        if (i11 < 0) {
                            break;
                        }
                        long[] jArr21 = new long[10];
                        long[] jArr22 = new long[10];
                        long[] jArr23 = new long[10];
                        dok.e(jArr21, jArr, jArr18);
                        dok.e(jArr22, jArr19, jArr20);
                        dok.e(jArr23, jArr20, jArr18);
                        long[] jArr24 = new long[10];
                        dok.i(jArr, jArr21);
                        dok.i(jArr20, jArr22);
                        dok.i(jArr18, jArr23);
                        dok.k(jArr18, jArr18, jArr18);
                        dok.k(jArr19, jArr21, jArr22);
                        dok.i(jArr24, jArr19);
                        dok.k(jArr19, jArr20, jArr);
                        dok.j(jArr20, jArr20, jArr);
                        dok.j(jArr, jArr24, jArr19);
                        dok.j(jArr18, jArr18, jArr20);
                        byte b2 = bArrP[i11];
                        if (b2 > 0) {
                            oj8.l0(oj8Var2, j27Var2);
                            d77.b(j27Var2, oj8Var2, sl4VarArr[bArrP[i11] / 2]);
                        } else if (b2 < 0) {
                            oj8.l0(oj8Var2, j27Var2);
                            d77.q(j27Var2, oj8Var2, sl4VarArr[(-bArrP[i11]) / 2]);
                        }
                        byte b3 = bArrP2[i11];
                        if (b3 > 0) {
                            oj8.l0(oj8Var2, j27Var2);
                            d77.b(j27Var2, oj8Var2, tl4.e[bArrP2[i11] / 2]);
                        } else if (b3 < 0) {
                            oj8.l0(oj8Var2, j27Var2);
                            d77.q(j27Var2, oj8Var2, tl4.e[(-bArrP2[i11]) / 2]);
                        }
                        i11--;
                    }
                    long[] jArr25 = new long[10];
                    long[] jArr26 = new long[10];
                    long[] jArr27 = new long[10];
                    dok.e(jArr25, jArr, jArr18);
                    dok.e(jArr26, jArr19, jArr20);
                    dok.e(jArr27, jArr20, jArr18);
                    long[] jArr28 = new long[10];
                    long[] jArr29 = new long[10];
                    long[] jArr30 = new long[10];
                    long[] jArr31 = new long[10];
                    long[] jArr32 = new long[10];
                    long[] jArr33 = new long[10];
                    long[] jArr34 = new long[10];
                    long[] jArr35 = new long[10];
                    long[] jArr36 = new long[10];
                    long[] jArr37 = new long[10];
                    long[] jArr38 = new long[10];
                    long[] jArr39 = new long[10];
                    long[] jArr40 = new long[10];
                    dok.i(jArr31, jArr27);
                    dok.i(jArr40, jArr31);
                    dok.i(jArr39, jArr40);
                    dok.e(jArr32, jArr39, jArr27);
                    dok.e(jArr33, jArr32, jArr31);
                    dok.i(jArr39, jArr33);
                    dok.e(jArr34, jArr39, jArr32);
                    dok.i(jArr39, jArr34);
                    dok.i(jArr40, jArr39);
                    dok.i(jArr39, jArr40);
                    dok.i(jArr40, jArr39);
                    dok.i(jArr39, jArr40);
                    dok.e(jArr35, jArr39, jArr34);
                    dok.i(jArr39, jArr35);
                    dok.i(jArr40, jArr39);
                    for (int i14 = 2; i14 < 10; i14 += 2) {
                        dok.i(jArr39, jArr40);
                        dok.i(jArr40, jArr39);
                    }
                    dok.e(jArr36, jArr40, jArr35);
                    dok.i(jArr39, jArr36);
                    dok.i(jArr40, jArr39);
                    for (int i15 = 2; i15 < 20; i15 += 2) {
                        dok.i(jArr39, jArr40);
                        dok.i(jArr40, jArr39);
                    }
                    dok.e(jArr39, jArr40, jArr36);
                    dok.i(jArr40, jArr39);
                    dok.i(jArr39, jArr40);
                    for (int i16 = 2; i16 < 10; i16 += 2) {
                        dok.i(jArr40, jArr39);
                        dok.i(jArr39, jArr40);
                    }
                    dok.e(jArr37, jArr39, jArr35);
                    dok.i(jArr39, jArr37);
                    dok.i(jArr40, jArr39);
                    for (int i17 = 2; i17 < 50; i17 += 2) {
                        dok.i(jArr39, jArr40);
                        dok.i(jArr40, jArr39);
                    }
                    dok.e(jArr38, jArr40, jArr37);
                    dok.i(jArr40, jArr38);
                    dok.i(jArr39, jArr40);
                    for (int i18 = 2; i18 < 100; i18 += 2) {
                        dok.i(jArr40, jArr39);
                        dok.i(jArr39, jArr40);
                    }
                    dok.e(jArr40, jArr39, jArr38);
                    dok.i(jArr39, jArr40);
                    dok.i(jArr40, jArr39);
                    for (int i19 = 2; i19 < 50; i19 += 2) {
                        dok.i(jArr39, jArr40);
                        dok.i(jArr40, jArr39);
                    }
                    dok.e(jArr39, jArr40, jArr37);
                    dok.i(jArr40, jArr39);
                    dok.i(jArr39, jArr40);
                    dok.i(jArr40, jArr39);
                    dok.i(jArr39, jArr40);
                    dok.i(jArr40, jArr39);
                    dok.e(jArr28, jArr40, jArr33);
                    dok.e(jArr29, jArr25, jArr28);
                    dok.e(jArr30, jArr26, jArr28);
                    byte[] bArrC = dok.c(jArr30);
                    bArrC[31] = (byte) (bArrC[31] ^ ((dok.c(jArr29)[0] & 1) << 7));
                    for (int i20 = 0; i20 < 32; i20++) {
                        if (bArrC[i20] != bArr[i20]) {
                            break;
                        }
                    }
                    return;
                }
                i--;
                bArr3 = bArr;
            }
        }
        throw new GeneralSecurityException("Signature check failed.");
    }

    public final void I(int i, Object obj, qod qodVar) {
        mj2 mj2Var = (mj2) this.t;
        mj2Var.t(i, 3);
        qodVar.g((n2) obj, mj2Var.a);
        mj2Var.t(i, 4);
    }

    public final void K(j7k j7kVar) {
        ((CopyOnWriteArrayList) this.t).add(0, j7kVar);
    }

    @Override // defpackage.sk9
    public final void a(uj9 uj9Var, boolean z) {
        switch (this.q) {
            case 3:
                if (uj9Var instanceof qdg) {
                    ((qdg) uj9Var).z.l().d(false);
                }
                sk9 sk9Var = ((ge) this.t).w;
                if (sk9Var != null) {
                    sk9Var.a(uj9Var, z);
                }
                break;
            default:
                ((t70) this.t).v(uj9Var);
                break;
        }
    }

    @Override // defpackage.nd0
    public final Object b(hqd hqdVar, Float f, Float f2, jyf jyfVar, myf myfVar) {
        Object objF = bv3.f(hqdVar, f.floatValue(), leg.G(0.0f, f2.floatValue(), 28), (ev3) this.t, jyfVar, myfVar);
        return objF == jc3.q ? objF : (y20) objF;
    }

    @Override // defpackage.tq4
    public final Object c() {
        return ((fr4) this.t).d(null);
    }

    @Override // defpackage.a1j
    public final int d(float f, float f2, float f3) {
        u71 u71Var = (u71) this.t;
        u71Var.c(f, f2, f3, u71Var.d.b, 0.0d);
        double d = u71Var.h;
        float[] fArr = w71.a;
        return (w71.h(u71Var.s * d) << 16) | (-16777216) | (w71.h(u71Var.t * d) << 8) | w71.h(u71Var.u * d);
    }

    @Override // defpackage.am7
    public final boolean e() {
        return false;
    }

    @Override // defpackage.ix1
    public final void f(cx1 cx1Var, obd obdVar) {
        ((fy1) this.t).u(obdVar, qx1.t);
    }

    @Override // defpackage.ix1
    public final void h(cx1 cx1Var, IOException iOException) {
        ((fy1) this.t).f(new acd(iOException));
    }

    @Override // defpackage.am7
    public final int k(w04 w04Var, int i) {
        cc ccVar = (cc) this.t;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            int i2 = ccVar.i();
            xw2.x(syfVarR, syfVarU, gt5VarE);
            if (i2 == 0) {
                return 0;
            }
            return zsk.u(i2, (i * 10) / 100, i / 2);
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }

    @Override // defpackage.cla
    public final void m(Object obj) {
        ns7 ns7Var = (ns7) obj;
        t64 t64Var = (t64) this.t;
        if (ns7Var == null || !t64Var.p0) {
            return;
        }
        throw new IllegalStateException("Fragment " + t64Var + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    @Override // defpackage.sk9
    public final boolean n(uj9 uj9Var) {
        switch (this.q) {
            case 3:
                ge geVar = (ge) this.t;
                if (uj9Var != geVar.u) {
                    zj9 zj9Var = ((qdg) uj9Var).A;
                    sk9 sk9Var = geVar.w;
                    if (sk9Var != null) {
                        return sk9Var.n(uj9Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((t70) this.t).D.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(108, uj9Var);
                return true;
        }
    }

    public final yo0 o() {
        ap0 ap0Var = (ap0) this.t;
        if (ap0Var != null) {
            return new yo0(ap0Var);
        }
        ds.r("Missing required properties: profilingTrigger");
        return null;
    }

    public final lq0 p() {
        return new lq0((Integer) this.t);
    }

    public final void q(char c) {
        if (c <= 127) {
            ((BitSet) this.t).set(c);
        } else {
            ds.i("Can only match ASCII characters");
        }
    }

    public final boolean r() {
        return ((zj7) this.t).getValue() != null;
    }

    public final ccd s(f2f f2fVar) {
        byte[] bArr = f2fVar.a;
        byte[] bArr2 = f2fVar.b;
        ey3 ey3Var = (ey3) ((zj7) this.t).getValue();
        if (ey3Var == null) {
            return new zbd(l2f.UNKNOWN);
        }
        if (!ey3Var.a(f2fVar.c, ze0.b1(bArr2, bArr))) {
            return new zbd(l2f.INVALID_INTERMEDIATE_KEY_SIGNATURE);
        }
        xw2 xw2Var = uk4.t;
        return new Date(uk4.d(bki.d0(ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN).getInt(), yk4.DAYS))).before(new Date()) ? new zbd(l2f.INTERMEDIATE_KEY_EXPIRED) : new bcd(new ey3(bArr));
    }

    public final cr6 t(String str, String str2, hz3 hz3Var, pp3 pp3Var) {
        try {
            return new cr6((HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection())), str2, hz3Var, pp3Var, new er4((byte) 14), (eg3) this.t);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Url is malformed.", e);
        } catch (IOException e2) {
            throw new IllegalStateException("Http connection could not be created.", e2);
        }
    }

    public final void u() {
        ((HttpURLConnection) this.t).disconnect();
    }

    public final void v(byte b) {
        ((Parcel) this.t).writeByte(b);
    }

    public final void w(float f) {
        ((Parcel) this.t).writeFloat(f);
    }

    public final void x(long j) {
        long jB = e6h.b(j);
        byte b = 0;
        if (!f6h.a(jB, 0L)) {
            if (f6h.a(jB, 4294967296L)) {
                b = 1;
            } else if (f6h.a(jB, 8589934592L)) {
                b = 2;
            }
        }
        v(b);
        if (f6h.a(e6h.b(j), 0L)) {
            return;
        }
        w(e6h.c(j));
    }

    public final String y(ea8 ea8Var, String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, (ULocale) this.t);
        simpleDateFormat.setTimeZone(TimeZone.GMT_ZONE);
        String str2 = simpleDateFormat.format(new Date(ea8Var.q.toEpochDay() * 86400000));
        str2.getClass();
        return str2;
    }

    public final InputStream z() throws IOException {
        InputStream inputStream = ((HttpURLConnection) this.t).getInputStream();
        inputStream.getClass();
        return inputStream;
    }

    public void g(int i) {
    }

    public void j(int i) {
    }

    public void l(int i, float f) {
    }

    public /* synthetic */ ztk(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    public ztk(byte b) {
        this.q = b;
        switch (b) {
            case 22:
                this.t = new zjd();
                break;
            default:
                this.t = new CopyOnWriteArrayList();
                break;
        }
    }

    public ztk(w7 w7Var) {
        this.q = (byte) 2;
        byte b = 0;
        this.t = new my0(new f9(w7Var.h, b), new b9(3, (ja3) null, b), (byte) 4);
    }

    public ztk(et5 et5Var) {
        this.q = (byte) 25;
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3.u));
        this.t = e77.H(ip7.q, new ga(et5Var, (byte) 16));
        i53.A(da3VarA, null, null, new tf1(this, null, (byte) 9), 3);
    }

    public ztk(String str) {
        this.q = (byte) 12;
        this.t = ULocale.forLanguageTag(str);
    }

    public ztk(mj2 mj2Var) {
        this.q = (byte) 13;
        Charset charset = k67.a;
        this.t = mj2Var;
        mj2Var.a = this;
    }

    public /* synthetic */ ztk(byte b, boolean z) {
        this.q = b;
    }

    public ztk(vjk vjkVar) {
        this.q = (byte) 26;
        er4 er4Var = lyb.U;
        this.t = new HashSet((Collection) vjkVar.q);
    }

    public ztk(w81 w81Var) {
        this.q = (byte) 10;
        w81Var.getClass();
        this.t = new u71(w81Var, 120, false, 0.0d, false, 1.0d);
    }
}
