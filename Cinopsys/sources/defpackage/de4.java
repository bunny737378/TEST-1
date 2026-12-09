package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class de4 {
    public static final LinkedHashSet u;
    public static final Map v;
    public v1g a;
    public boolean e;
    public boolean i;
    public final ArrayList j;
    public final vm4 k;
    public final ArrayList l;
    public final ArrayList m;
    public final ArrayList n;
    public final HashSet o;
    public final int p;
    public final be4 q;
    public final ArrayList s;
    public final ArrayList t;
    public int b = -1;
    public int c = 0;
    public int d = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public final hz3 r = new hz3((byte) 0);

    static {
        Object[] objArr = {ej1.class, wa6.class, p85.class, ul6.class, k6h.class, kw7.class, jz6.class};
        ArrayList arrayList = new ArrayList(7);
        for (int i = 0; i < 7; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        u = new LinkedHashSet(Collections.unmodifiableList(arrayList));
        HashMap map = new HashMap();
        map.put(ej1.class, new jj1((byte) 0));
        map.put(wa6.class, new jj1((byte) 2));
        map.put(p85.class, new jj1((byte) 1));
        map.put(ul6.class, new jj1((byte) 3));
        map.put(k6h.class, new jj1((byte) 7));
        map.put(kw7.class, new jj1((byte) 5));
        map.put(jz6.class, new jj1((byte) 4));
        v = Collections.unmodifiableMap(map);
    }

    public de4(ArrayList arrayList, vm4 vm4Var, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, HashSet hashSet) {
        ArrayList arrayList5 = new ArrayList();
        this.s = arrayList5;
        this.t = new ArrayList();
        this.j = arrayList;
        this.k = vm4Var;
        this.l = arrayList2;
        this.m = arrayList3;
        this.n = arrayList4;
        this.o = hashSet;
        this.p = 1;
        be4 be4Var = new be4((byte) 0);
        this.q = be4Var;
        arrayList5.add(new ce4(be4Var, 0));
    }

    public final void a(ce4 ce4Var) {
        u uVar = ce4Var.a;
        while (!g().c(uVar.f())) {
            e(1);
        }
        g().f().c(uVar.f());
        this.s.add(ce4Var);
    }

    public final void b() {
        CharSequence charSequenceSubSequence;
        int i;
        y1g y1gVar;
        int i2;
        boolean z = this.e;
        int i3 = this.c;
        v1g v1gVar = this.a;
        if (z) {
            CharSequence charSequence = v1gVar.a;
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(i3 + 1, charSequence.length());
            int i4 = 4 - (this.d % 4);
            StringBuilder sb = new StringBuilder(charSequenceSubSequence2.length() + i4);
            for (int i5 = 0; i5 < i4; i5++) {
                sb.append(' ');
            }
            sb.append(charSequenceSubSequence2);
            charSequenceSubSequence = sb.toString();
        } else if (i3 == 0) {
            charSequenceSubSequence = v1gVar.a;
        } else {
            CharSequence charSequence2 = v1gVar.a;
            charSequenceSubSequence = charSequence2.subSequence(i3, charSequence2.length());
        }
        g().a(new v1g(charSequenceSubSequence, (this.p != 3 || (i = this.c) >= (i2 = (y1gVar = this.a.b).d)) ? null : y1gVar.a(i, i2)));
        c();
    }

    public final void c() {
        int i = 1;
        if (this.p == 1) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                return;
            }
            ce4 ce4Var = (ce4) arrayList.get(i);
            int iMin = Math.min(ce4Var.b, this.c);
            if (this.a.a.length() - iMin != 0) {
                u uVar = ce4Var.a;
                y1g y1gVar = this.a.b;
                uVar.b(y1gVar.a(iMin, y1gVar.d));
            }
            i++;
        }
    }

    public final void d() {
        char cCharAt = this.a.a.charAt(this.c);
        this.c++;
        int i = this.d;
        if (cCharAt == '\t') {
            this.d = (4 - (i % 4)) + i;
        } else {
            this.d = i + 1;
        }
    }

    public final void e(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList = this.s;
            u uVar = ((ce4) arrayList.remove(arrayList.size() - 1)).a;
            for (gz3 gz3Var : uVar.g()) {
                hz3 hz3Var = this.r;
                hz3Var.getClass();
                HashMap map = hz3Var.b;
                gz3Var.getClass();
                gz3 gz3Var2 = (gz3) map.get(uv7.class);
                if (gz3Var2 == null) {
                    map.put(uv7.class, gz3Var);
                } else {
                    for (Map.Entry entry : gz3Var.a.entrySet()) {
                        gz3Var2.a.putIfAbsent((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            uVar.e();
            this.t.add(uVar);
        }
    }

    public final void f() {
        int i = this.c;
        int i2 = this.d;
        this.i = true;
        int length = this.a.a.length();
        while (i < length) {
            char cCharAt = this.a.a.charAt(i);
            if (cCharAt == '\t') {
                i++;
                i2 += 4 - (i2 % 4);
            } else if (cCharAt != ' ') {
                this.i = false;
                break;
            } else {
                i++;
                i2++;
            }
        }
        this.f = i;
        this.g = i2;
        this.h = i2 - this.d;
    }

    public final u g() {
        return ((ce4) lra.m(1, this.s)).a;
    }

    /* JADX WARN: Code duplicated, block: B:196:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:285:0x058c  */
    /* JADX WARN: Code duplicated, block: B:288:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:290:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:292:0x05af  */
    /* JADX WARN: Code duplicated, block: B:294:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:297:0x05bf A[LOOP:13: B:293:0x05b5->B:297:0x05bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:300:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:301:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:303:0x05da  */
    /* JADX WARN: Code duplicated, block: B:306:0x05e4 A[LOOP:14: B:302:0x05d8->B:306:0x05e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:309:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:310:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:312:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:314:0x0606  */
    /* JADX WARN: Code duplicated, block: B:316:0x0623  */
    /* JADX WARN: Code duplicated, block: B:317:0x0628  */
    /* JADX WARN: Code duplicated, block: B:336:0x0677 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:337:0x0679 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:339:0x0683  */
    /* JADX WARN: Code duplicated, block: B:341:0x0686  */
    /* JADX WARN: Code duplicated, block: B:343:0x06a1 A[PHI: r26 r27
      0x06a1: PHI (r26v14 u) = 
      (r26v9 u)
      (r26v9 u)
      (r26v10 u)
      (r26v10 u)
      (r26v10 u)
      (r26v10 u)
      (r26v11 u)
      (r26v11 u)
      (r26v11 u)
      (r26v12 u)
      (r26v12 u)
      (r26v12 u)
      (r26v13 u)
      (r26v13 u)
      (r26v16 u)
      (r26v16 u)
      (r26v16 u)
      (r26v16 u)
     binds: [B:319:0x0636, B:340:0x0684, B:244:0x04c4, B:311:0x05f8, B:313:0x0604, B:317:0x0628, B:228:0x0463, B:230:0x046b, B:463:0x06a1, B:221:0x0429, B:223:0x042d, B:225:0x0439, B:139:0x02a0, B:202:0x03b2, B:137:0x0291, B:131:0x025c, B:133:0x0262, B:135:0x0277] A[DONT_GENERATE, DONT_INLINE]
      0x06a1: PHI (r27v10 int) = 
      (r27v5 int)
      (r27v5 int)
      (r27v6 int)
      (r27v6 int)
      (r27v6 int)
      (r27v6 int)
      (r27v7 int)
      (r27v7 int)
      (r27v7 int)
      (r27v8 int)
      (r27v8 int)
      (r27v8 int)
      (r27v9 int)
      (r27v9 int)
      (r27v12 int)
      (r27v14 int)
      (r27v14 int)
      (r27v14 int)
     binds: [B:319:0x0636, B:340:0x0684, B:244:0x04c4, B:311:0x05f8, B:313:0x0604, B:317:0x0628, B:228:0x0463, B:230:0x046b, B:463:0x06a1, B:221:0x0429, B:223:0x042d, B:225:0x0439, B:139:0x02a0, B:202:0x03b2, B:137:0x0291, B:131:0x025c, B:133:0x0262, B:135:0x0277] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:391:0x0792  */
    /* JADX WARN: Code duplicated, block: B:473:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x05e2 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:153:0x02df. Please report as an issue. */
    public final void h(int i, String str) {
        ArrayList arrayList;
        u uVar;
        int i2;
        lj1 lj1Var;
        int i3;
        List listUnmodifiableList;
        int i4;
        char cCharAt;
        q85 q85Var;
        lj1 lj1Var2;
        char cCharAt2;
        int i5;
        int length;
        int i6;
        vc0 vc0VarW;
        ArrayList arrayList2;
        lj1 lj1Var3;
        int size;
        int i7;
        int length2;
        xa6 xa6Var;
        char c;
        boolean z;
        int i8;
        lw7 lw7Var;
        char cCharAt3;
        lw7 lw7Var2;
        int i9;
        boolean z2;
        char c2;
        int i10;
        int i11;
        boolean z3;
        boolean z4;
        int i12;
        String strReplace = str;
        this.b++;
        int i13 = 0;
        this.c = 0;
        this.d = 0;
        this.e = false;
        if (strReplace.indexOf(0) != -1) {
            strReplace = strReplace.replace((char) 0, (char) 65533);
        }
        this.a = new v1g(strReplace, this.p != 1 ? new y1g(this.b, 0, i, strReplace.length()) : null);
        int i14 = 1;
        int i15 = 1;
        while (true) {
            arrayList = this.s;
            if (i14 >= arrayList.size()) {
                break;
            }
            ce4 ce4Var = (ce4) arrayList.get(i14);
            u uVar2 = ce4Var.a;
            f();
            bj1 bj1VarJ = uVar2.j(this);
            if (bj1VarJ == null) {
                break;
            }
            ce4Var.b = this.c;
            if (bj1VarJ.c) {
                c();
                e(arrayList.size() - i14);
                return;
            }
            int i16 = bj1VarJ.a;
            if (i16 != -1) {
                j(i16);
            } else {
                int i17 = bj1VarJ.b;
                if (i17 != -1) {
                    i(i17);
                }
            }
            i15++;
            i14++;
        }
        int size2 = arrayList.size() - i15;
        u uVar3 = ((ce4) arrayList.get(i15 - 1)).a;
        int i18 = this.c;
        boolean zH = (uVar3.f() instanceof n3b) || uVar3.h();
        boolean z5 = false;
        while (true) {
            if (zH) {
                int i19 = this.c;
                f();
                if (!this.i) {
                    int i20 = 4;
                    if (this.h >= 4 || !Character.isLetter(Character.codePointAt(this.a.a, this.f))) {
                        vjk vjkVar = new vjk(uVar3);
                        ArrayList arrayList3 = this.j;
                        int size3 = arrayList3.size();
                        int i21 = i13;
                        while (true) {
                            if (i21 < size3) {
                                Object obj = arrayList3.get(i21);
                                i21++;
                                int i22 = i13;
                                char c3 = ' ';
                                char c4 = '\t';
                                switch (((jj1) obj).a) {
                                    case 0:
                                        uVar = uVar3;
                                        i2 = i19;
                                        int i23 = this.f;
                                        CharSequence charSequence = this.a.a;
                                        i4 = 4;
                                        if (this.h >= 4 || i23 >= charSequence.length() || charSequence.charAt(i23) != '>') {
                                            lj1Var = null;
                                        } else {
                                            int i24 = this.d + this.h;
                                            int i25 = i24 + 1;
                                            CharSequence charSequence2 = this.a.a;
                                            int i26 = i23 + 1;
                                            if (i26 < charSequence2.length() && ((cCharAt = charSequence2.charAt(i26)) == '\t' || cCharAt == ' ')) {
                                                i25 = i24 + 2;
                                            }
                                            lj1Var = new lj1(new u[]{new kj1()});
                                            lj1Var.c = i25;
                                        }
                                        break;
                                    case 1:
                                        uVar = uVar3;
                                        i2 = i19;
                                        int i27 = this.h;
                                        if (i27 < 4) {
                                            int i28 = this.f;
                                            CharSequence charSequence3 = this.a.a;
                                            int length3 = charSequence3.length();
                                            int i29 = i28;
                                            int i30 = 0;
                                            int i31 = 0;
                                            while (i29 < length3) {
                                                int i32 = length3;
                                                char cCharAt4 = charSequence3.charAt(i29);
                                                if (cCharAt4 == '`') {
                                                    i30++;
                                                } else if (cCharAt4 != '~') {
                                                    if (i30 >= 3 || i31 != 0) {
                                                        if (i31 >= 3 || i30 != 0) {
                                                            q85Var = null;
                                                        } else {
                                                            q85Var = new q85('~', i31, i27);
                                                        }
                                                    } else if (jz1.z('`', charSequence3, i29 + i30) == -1) {
                                                        q85Var = new q85('`', i30, i27);
                                                    } else {
                                                        q85Var = null;
                                                    }
                                                    if (q85Var != null) {
                                                        lj1Var2 = new lj1(new u[]{q85Var});
                                                        lj1Var2.b = q85Var.a.h.intValue() + i29;
                                                        lj1Var = lj1Var2;
                                                    }
                                                    i4 = 4;
                                                } else {
                                                    i31++;
                                                }
                                                i29++;
                                                length3 = i32;
                                                break;
                                            }
                                            if (i30 >= 3) {
                                                if (i31 >= 3) {
                                                    q85Var = null;
                                                } else {
                                                    q85Var = null;
                                                }
                                            } else if (i31 >= 3) {
                                                q85Var = null;
                                            } else {
                                                q85Var = null;
                                            }
                                            if (q85Var != null) {
                                                lj1Var2 = new lj1(new u[]{q85Var});
                                                lj1Var2.b = q85Var.a.h.intValue() + i29;
                                                lj1Var = lj1Var2;
                                            }
                                            i4 = 4;
                                        }
                                        lj1Var = null;
                                        i4 = 4;
                                        break;
                                    case 2:
                                        uVar = uVar3;
                                        i2 = i19;
                                        if (this.h < 4) {
                                            v1g v1gVar = this.a;
                                            int i33 = this.f;
                                            CharSequence charSequence4 = v1gVar.a;
                                            if (charSequence4.charAt(i33) == '#') {
                                                v1g v1gVarA = v1gVar.a(i33, charSequence4.length());
                                                ArrayList arrayList4 = new ArrayList();
                                                arrayList4.add(v1gVarA);
                                                bod bodVar = new bod(arrayList4);
                                                int iF = bodVar.f('#');
                                                if (iF == 0 || iF > 6) {
                                                    xa6Var = null;
                                                } else if (bodVar.d()) {
                                                    char cJ = bodVar.j();
                                                    if (cJ != ' ') {
                                                        c = '\t';
                                                        if (cJ != '\t') {
                                                            xa6Var = null;
                                                        }
                                                    } else {
                                                        c = '\t';
                                                    }
                                                    bodVar.m();
                                                    wpc wpcVarK = bodVar.k();
                                                    wpc wpcVarK2 = wpcVarK;
                                                    boolean z6 = true;
                                                    while (bodVar.d()) {
                                                        char cJ2 = bodVar.j();
                                                        if (cJ2 == c || cJ2 == ' ') {
                                                            bodVar.g();
                                                            z6 = true;
                                                        } else if (cJ2 != '#') {
                                                            bodVar.g();
                                                            wpcVarK2 = bodVar.k();
                                                            z6 = false;
                                                        } else if (z6) {
                                                            bodVar.f('#');
                                                            int iM = bodVar.m();
                                                            if (bodVar.d()) {
                                                                wpcVarK2 = bodVar.k();
                                                            }
                                                            z6 = iM > 0;
                                                        } else {
                                                            bodVar.g();
                                                            wpcVarK2 = bodVar.k();
                                                        }
                                                        c = '\t';
                                                    }
                                                    vc0 vc0VarC = bodVar.c(wpcVarK, wpcVarK2);
                                                    xa6Var = vc0VarC.d().isEmpty() ? new xa6(iF, new vc0((byte) 4)) : new xa6(iF, vc0VarC);
                                                } else {
                                                    xa6Var = new xa6(iF, new vc0((byte) 4));
                                                }
                                                if (xa6Var != null) {
                                                    lj1Var = new lj1(new u[]{xa6Var});
                                                    lj1Var.b = charSequence4.length();
                                                } else {
                                                    cCharAt2 = charSequence4.charAt(i33);
                                                    if (cCharAt2 != '-') {
                                                        length = charSequence4.length();
                                                        for (i5 = i33 + 1; i5 < length; i5++) {
                                                            if (charSequence4.charAt(i5) != '-') {
                                                                length = i5;
                                                                if (jz1.R(length, charSequence4.length(), charSequence4) >= charSequence4.length()) {
                                                                    i6 = 2;
                                                                } else {
                                                                    i6 = 0;
                                                                }
                                                            }
                                                        }
                                                        if (jz1.R(length, charSequence4.length(), charSequence4) >= charSequence4.length()) {
                                                            i6 = 2;
                                                        } else {
                                                            i6 = 0;
                                                        }
                                                    } else if (cCharAt2 == '=') {
                                                        length2 = charSequence4.length();
                                                        for (i7 = i33 + 1; i7 < length2; i7++) {
                                                            if (charSequence4.charAt(i7) != '=') {
                                                                length2 = i7;
                                                                if (jz1.R(length2, charSequence4.length(), charSequence4) >= charSequence4.length()) {
                                                                    i6 = 1;
                                                                } else {
                                                                    i6 = 0;
                                                                }
                                                            }
                                                        }
                                                        if (jz1.R(length2, charSequence4.length(), charSequence4) >= charSequence4.length()) {
                                                            i6 = 1;
                                                        } else {
                                                            i6 = 0;
                                                        }
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                    if (i6 > 0) {
                                                        vc0VarW = vjkVar.w();
                                                        arrayList2 = vc0VarW.b;
                                                        if (arrayList2.isEmpty()) {
                                                            lj1Var = null;
                                                        } else {
                                                            lj1Var3 = new lj1(new u[]{new xa6(i6, vc0VarW)});
                                                            lj1Var3.b = charSequence4.length();
                                                            size = arrayList2.size();
                                                            if (size >= 1) {
                                                                lj1Var3.d = size;
                                                                lj1Var = lj1Var3;
                                                            } else {
                                                                ds.i("Lines must be >= 1");
                                                                lj1Var = null;
                                                            }
                                                        }
                                                    } else {
                                                        lj1Var = null;
                                                    }
                                                }
                                            } else {
                                                cCharAt2 = charSequence4.charAt(i33);
                                                if (cCharAt2 != '-') {
                                                    length = charSequence4.length();
                                                    while (i5 < length) {
                                                        if (charSequence4.charAt(i5) != '-') {
                                                            length = i5;
                                                            if (jz1.R(length, charSequence4.length(), charSequence4) >= charSequence4.length()) {
                                                                i6 = 2;
                                                            } else {
                                                                i6 = 0;
                                                            }
                                                        }
                                                    }
                                                    if (jz1.R(length, charSequence4.length(), charSequence4) >= charSequence4.length()) {
                                                        i6 = 2;
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                } else if (cCharAt2 == '=') {
                                                    length2 = charSequence4.length();
                                                    while (i7 < length2) {
                                                        if (charSequence4.charAt(i7) != '=') {
                                                            length2 = i7;
                                                            if (jz1.R(length2, charSequence4.length(), charSequence4) >= charSequence4.length()) {
                                                                i6 = 1;
                                                            } else {
                                                                i6 = 0;
                                                            }
                                                        }
                                                    }
                                                    if (jz1.R(length2, charSequence4.length(), charSequence4) >= charSequence4.length()) {
                                                        i6 = 1;
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                } else {
                                                    i6 = 0;
                                                }
                                                if (i6 > 0) {
                                                    vc0VarW = vjkVar.w();
                                                    arrayList2 = vc0VarW.b;
                                                    if (arrayList2.isEmpty()) {
                                                        lj1Var3 = new lj1(new u[]{new xa6(i6, vc0VarW)});
                                                        lj1Var3.b = charSequence4.length();
                                                        size = arrayList2.size();
                                                        if (size >= 1) {
                                                            lj1Var3.d = size;
                                                            lj1Var = lj1Var3;
                                                        } else {
                                                            ds.i("Lines must be >= 1");
                                                            lj1Var = null;
                                                        }
                                                    } else {
                                                        lj1Var = null;
                                                    }
                                                } else {
                                                    lj1Var = null;
                                                }
                                            }
                                        } else {
                                            lj1Var = null;
                                        }
                                        i4 = 4;
                                        break;
                                    case 3:
                                        uVar = uVar3;
                                        i2 = i19;
                                        int i34 = this.f;
                                        CharSequence charSequence5 = this.a.a;
                                        if (this.h >= 4 || charSequence5.charAt(i34) != '<') {
                                            lj1Var = null;
                                        } else {
                                            int i35 = 1;
                                            while (true) {
                                                if (i35 <= 7) {
                                                    if (i35 != 7 || (!(((u) vjkVar.q).f() instanceof n3b) && !g().d())) {
                                                        Pattern[] patternArr = vl6.e[i35];
                                                        Pattern pattern = patternArr[0];
                                                        Pattern pattern2 = patternArr[1];
                                                        if (pattern.matcher(charSequence5.subSequence(i34, charSequence5.length())).find()) {
                                                            lj1Var = new lj1(new u[]{new vl6(pattern2)});
                                                            lj1Var.b = this.c;
                                                        }
                                                    }
                                                    i35++;
                                                } else {
                                                    lj1Var = null;
                                                }
                                            }
                                        }
                                        i4 = 4;
                                        break;
                                    case 4:
                                        uVar = uVar3;
                                        i2 = i19;
                                        if (this.h < 4 || this.i || (g().f() instanceof n3b)) {
                                            lj1Var = null;
                                        } else {
                                            lj1Var = new lj1(new u[]{new xa6()});
                                            lj1Var.c = this.d + 4;
                                        }
                                        i4 = 4;
                                        break;
                                    case 5:
                                        uVar = uVar3;
                                        i2 = i19;
                                        u uVar4 = (u) vjkVar.q;
                                        int i36 = this.h;
                                        if (i36 < 4) {
                                            int i37 = this.f;
                                            int i38 = this.d + i36;
                                            boolean zIsEmpty = vjkVar.w().b.isEmpty();
                                            CharSequence charSequence6 = this.a.a;
                                            char cCharAt5 = charSequence6.charAt(i37);
                                            if (cCharAt5 == '*' || cCharAt5 == '+' || cCharAt5 == '-') {
                                                z = zIsEmpty;
                                                i8 = i38;
                                                int i39 = i37 + 1;
                                                if (i39 >= charSequence6.length() || (cCharAt3 = charSequence6.charAt(i39)) == '\t' || cCharAt3 == ' ') {
                                                    hq1 hq1Var = new hq1();
                                                    hq1Var.g = String.valueOf(cCharAt5);
                                                    lw7Var = new lw7(hq1Var, i39);
                                                } else {
                                                    lw7Var = null;
                                                }
                                            } else {
                                                int length4 = charSequence6.length();
                                                z = zIsEmpty;
                                                int i40 = i37;
                                                int i41 = 0;
                                                while (true) {
                                                    i8 = i38;
                                                    if (i40 < length4) {
                                                        char cCharAt6 = charSequence6.charAt(i40);
                                                        int i42 = length4;
                                                        if (cCharAt6 != ')' && cCharAt6 != '.') {
                                                            switch (cCharAt6) {
                                                                case '0':
                                                                case '1':
                                                                case '2':
                                                                case '3':
                                                                case '4':
                                                                case '5':
                                                                case '6':
                                                                case '7':
                                                                case '8':
                                                                case '9':
                                                                    i41++;
                                                                    if (i41 <= 9) {
                                                                        i40++;
                                                                        i38 = i8;
                                                                        length4 = i42;
                                                                    }
                                                                    break;
                                                                default:
                                                                    break;
                                                            }
                                                        } else if (i41 >= 1) {
                                                            int i43 = i40 + 1;
                                                            if (i43 < charSequence6.length()) {
                                                                char cCharAt7 = charSequence6.charAt(i43);
                                                                c2 = cCharAt6;
                                                                if (cCharAt7 == '\t' || cCharAt7 == ' ') {
                                                                }
                                                            } else {
                                                                c2 = cCharAt6;
                                                            }
                                                            String string = charSequence6.subSequence(i37, i40).toString();
                                                            asa asaVar = new asa();
                                                            asaVar.h = Integer.valueOf(Integer.parseInt(string));
                                                            asaVar.g = String.valueOf(c2);
                                                            lw7Var = new lw7(asaVar, i43);
                                                        }
                                                    }
                                                    lw7Var = null;
                                                }
                                            }
                                            if (lw7Var != null) {
                                                kw7 kw7Var = lw7Var.a;
                                                int i44 = lw7Var.b;
                                                int i45 = (i44 - i37) + i8;
                                                int length5 = charSequence6.length();
                                                int i46 = i45;
                                                while (true) {
                                                    i9 = i45;
                                                    if (i44 < length5) {
                                                        char cCharAt8 = charSequence6.charAt(i44);
                                                        int i47 = i44;
                                                        if (cCharAt8 == '\t') {
                                                            i46 = (4 - (i46 % 4)) + i46;
                                                        } else if (cCharAt8 == ' ') {
                                                            i46++;
                                                        } else {
                                                            z2 = true;
                                                        }
                                                        i44 = i47 + 1;
                                                        i45 = i9;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                }
                                                if (z || ((!(kw7Var instanceof asa) || ((asa) kw7Var).h.intValue() == 1) && z2)) {
                                                    if (!z2 || i46 - i9 > 4) {
                                                        i46 = i9 + 1;
                                                    }
                                                    lw7Var2 = new lw7(kw7Var, i46);
                                                } else {
                                                    lw7Var2 = null;
                                                }
                                            } else {
                                                lw7Var2 = null;
                                            }
                                            if (lw7Var2 == null) {
                                                lj1Var = null;
                                            } else {
                                                kw7 kw7Var2 = lw7Var2.a;
                                                int i48 = lw7Var2.b;
                                                w38 w38Var = new w38(i48 - this.d);
                                                if (uVar4 instanceof mw7) {
                                                    kw7 kw7Var3 = ((mw7) uVar4).a;
                                                    if (((kw7Var3 instanceof hq1) && (kw7Var2 instanceof hq1)) ? Objects.equals(((hq1) kw7Var3).g, ((hq1) kw7Var2).g) : ((kw7Var3 instanceof asa) && (kw7Var2 instanceof asa)) ? Objects.equals(((asa) kw7Var3).g, ((asa) kw7Var2).g) : false) {
                                                        lj1Var2 = new lj1(new u[]{w38Var});
                                                        lj1Var2.c = i48;
                                                        lj1Var = lj1Var2;
                                                    }
                                                }
                                                lj1Var = new lj1(new u[]{new mw7(kw7Var2), w38Var});
                                                lj1Var.c = i48;
                                            }
                                        } else {
                                            lj1Var = null;
                                        }
                                        i4 = 4;
                                        break;
                                    case 6:
                                        uVar = uVar3;
                                        ArrayList arrayList5 = vjkVar.w().b;
                                        if (arrayList5.size() >= 1 && jz1.z('|', ((v1g) lra.m(1, arrayList5)).a, i22) != -1) {
                                            v1g v1gVar2 = this.a;
                                            CharSequence charSequence7 = v1gVar2.a(this.c, v1gVar2.a.length()).a;
                                            ArrayList arrayList6 = new ArrayList();
                                            int i49 = 0;
                                            boolean z7 = false;
                                            int i50 = 0;
                                            while (true) {
                                                if (i49 < charSequence7.length()) {
                                                    char cCharAt9 = charSequence7.charAt(i49);
                                                    int i51 = i49;
                                                    if (cCharAt9 == '\t' || cCharAt9 == ' ') {
                                                        i2 = i19;
                                                        i49 = i51 + 1;
                                                    } else {
                                                        i2 = i19;
                                                        if (cCharAt9 == '-' || cCharAt9 == ':') {
                                                            if (i50 != 0 || arrayList6.isEmpty()) {
                                                                if (cCharAt9 == ':') {
                                                                    i10 = i51 + 1;
                                                                    i11 = 1;
                                                                    z3 = true;
                                                                } else {
                                                                    i10 = i51;
                                                                    i11 = 0;
                                                                    z3 = false;
                                                                }
                                                                int i52 = i11;
                                                                boolean z8 = false;
                                                                while (i10 < charSequence7.length() && charSequence7.charAt(i10) == '-') {
                                                                    i10++;
                                                                    i52++;
                                                                    z8 = true;
                                                                }
                                                                if (z8) {
                                                                    if (i10 >= charSequence7.length() || charSequence7.charAt(i10) != ':') {
                                                                        z4 = false;
                                                                    } else {
                                                                        i10++;
                                                                        i52++;
                                                                        z4 = true;
                                                                    }
                                                                    int i53 = i52;
                                                                    arrayList6.add(new fwg(z3 ? z4 ? 2 : 1 : z4 ? 3 : 0, i53));
                                                                    i49 = i10;
                                                                    i50 = 0;
                                                                }
                                                            }
                                                        } else if (cCharAt9 == '|') {
                                                            i49 = i51 + 1;
                                                            int i54 = i50 + 1;
                                                            if (i54 <= 1) {
                                                                i50 = i54;
                                                                z7 = true;
                                                            }
                                                        }
                                                    }
                                                    i19 = i2;
                                                    charSequence7 = charSequence7;
                                                } else {
                                                    i2 = i19;
                                                    if (!z7) {
                                                    }
                                                }
                                                arrayList6 = null;
                                            }
                                            if (arrayList6 != null && !arrayList6.isEmpty()) {
                                                v1g v1gVar3 = (v1g) lra.m(1, arrayList5);
                                                if (arrayList6.size() >= gwg.l(v1gVar3).size()) {
                                                    lj1Var2 = new lj1(new u[]{new gwg(arrayList6, v1gVar3)});
                                                    lj1Var2.b = this.c;
                                                    lj1Var2.d = 1;
                                                    lj1Var = lj1Var2;
                                                }
                                                i4 = 4;
                                            }
                                        } else {
                                            i2 = i19;
                                        }
                                        lj1Var = null;
                                        i4 = 4;
                                        break;
                                    default:
                                        if (this.h < i20) {
                                            int i55 = this.f;
                                            CharSequence charSequence8 = this.a.a;
                                            int length6 = charSequence8.length();
                                            int i56 = i22;
                                            int i57 = i56;
                                            int i58 = i57;
                                            while (true) {
                                                uVar = uVar3;
                                                if (i55 < length6) {
                                                    char cCharAt10 = charSequence8.charAt(i55);
                                                    if (cCharAt10 == c4 || cCharAt10 == c3) {
                                                        i12 = i56;
                                                        i57 = i57;
                                                        i58 = i58;
                                                    } else if (cCharAt10 != '*') {
                                                        if (cCharAt10 == '-') {
                                                            i56++;
                                                        } else if (cCharAt10 == '_') {
                                                            i57++;
                                                        }
                                                        i12 = i56;
                                                    } else {
                                                        i12 = i56;
                                                        i58++;
                                                    }
                                                    i55++;
                                                    i56 = i12;
                                                    uVar3 = uVar;
                                                    c3 = ' ';
                                                    c4 = '\t';
                                                } else {
                                                    int i59 = i56;
                                                    int i60 = i57;
                                                    int i61 = i58;
                                                    if ((i59 >= 3 && i60 == 0 && i61 == 0) || ((i60 >= 3 && i59 == 0 && i61 == 0) || (i61 >= 3 && i59 == 0 && i60 == 0))) {
                                                        String.valueOf(charSequence8.subSequence(this.c, charSequence8.length()));
                                                        u[] uVarArr = new u[1];
                                                        uVarArr[i22] = new be4((byte) 1);
                                                        lj1Var = new lj1(uVarArr);
                                                        lj1Var.b = charSequence8.length();
                                                    }
                                                }
                                            }
                                            i2 = i19;
                                            i4 = 4;
                                        } else {
                                            uVar = uVar3;
                                        }
                                        lj1Var = null;
                                        i2 = i19;
                                        i4 = 4;
                                        break;
                                }
                                if (lj1Var == null) {
                                    i20 = i4;
                                    uVar3 = uVar;
                                    i19 = i2;
                                    i13 = 0;
                                }
                            } else {
                                uVar = uVar3;
                                i2 = i19;
                                lj1Var = null;
                            }
                        }
                        if (lj1Var == null) {
                            j(this.f);
                        } else {
                            int i62 = this.c;
                            if (size2 > 0) {
                                e(size2);
                                size2 = 0;
                            }
                            int i63 = lj1Var.b;
                            if (i63 != -1) {
                                j(i63);
                            } else {
                                int i64 = lj1Var.c;
                                if (i64 != -1) {
                                    i(i64);
                                }
                            }
                            if (lj1Var.d >= 1) {
                                u uVarG = g();
                                if (uVarG instanceof s3b) {
                                    int i65 = lj1Var.d;
                                    vv7 vv7Var = ((s3b) uVarG).b;
                                    ArrayList arrayList7 = vv7Var.d;
                                    i3 = 0;
                                    listUnmodifiableList = Collections.unmodifiableList(new ArrayList(arrayList7.subList(Math.max(arrayList7.size() - i65, 0), arrayList7.size())));
                                    ArrayList arrayList8 = vv7Var.b;
                                    if (i65 >= arrayList8.size()) {
                                        arrayList8.clear();
                                    } else {
                                        for (int i66 = 0; i66 < i65; i66++) {
                                            arrayList8.remove(arrayList8.size() - 1);
                                        }
                                    }
                                    if (i65 >= arrayList7.size()) {
                                        arrayList7.clear();
                                    } else {
                                        for (int i67 = 0; i67 < i65; i67++) {
                                            arrayList7.remove(arrayList7.size() - 1);
                                        }
                                    }
                                    e(1);
                                } else {
                                    i3 = 0;
                                    listUnmodifiableList = null;
                                }
                            } else {
                                i3 = 0;
                                listUnmodifiableList = null;
                            }
                            u[] uVarArr2 = (u[]) lj1Var.e;
                            int length7 = uVarArr2.length;
                            int i68 = i3;
                            while (i68 < length7) {
                                u uVar5 = uVarArr2[i68];
                                a(new ce4(uVar5, i62));
                                if (listUnmodifiableList != null) {
                                    uVar5.f().g(listUnmodifiableList);
                                }
                                i68++;
                                uVar = uVar5;
                                zH = uVar5.h();
                            }
                            i13 = i3;
                            uVar3 = uVar;
                            i18 = i2;
                            z5 = true;
                        }
                    }
                    i18 = i2;
                }
                uVar = uVar3;
                i2 = i19;
                j(this.f);
                i18 = i2;
            } else {
                uVar = uVar3;
            }
            if (!z5 && !this.i && g().d()) {
                ((ce4) lra.m(1, arrayList)).b = i18;
                b();
                return;
            }
            if (size2 > 0) {
                e(size2);
            }
            if (!uVar.h()) {
                b();
                return;
            } else if (this.i) {
                c();
                return;
            } else {
                a(new ce4(new s3b(), i18));
                b();
                return;
            }
        }
    }

    public final void i(int i) {
        int i2;
        int i3 = this.g;
        if (i >= i3) {
            this.c = this.f;
            this.d = i3;
        }
        int length = this.a.a.length();
        while (true) {
            i2 = this.d;
            if (i2 >= i || this.c == length) {
                break;
            } else {
                d();
            }
        }
        if (i2 <= i) {
            this.e = false;
            return;
        }
        this.c--;
        this.d = i;
        this.e = true;
    }

    public final void j(int i) {
        int i2 = this.f;
        if (i >= i2) {
            this.c = i2;
            this.d = this.g;
        }
        int length = this.a.a.length();
        while (true) {
            int i3 = this.c;
            if (i3 >= i || i3 == length) {
                break;
            } else {
                d();
            }
        }
        this.e = false;
    }
}
