package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ys0 {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    static {
        bn1.O("Shonen hero", "Magical girl", "Ninja", "Ronin", "Mecha pilot", "Cyber runner", "Kitsune", "Neko", "Oni", "Director", "Astronaut", "Detective", "Vampire", "Wizard", "Cowboy", "Superhero", "Pirate", "Kaiju", "Robot", "Alien", "Ghost", "Popcorn", "Clapperboard", "Ramen", "Spiky fighter", "Fighter prince", "Fox ninja", "Hero student", "Rubber pirate", "Three swords", "Reindeer doctor", "Bald hero", "Blindfold sorcerer", "Demon slayer", "Bamboo girl", "Captain", "Sugar sleuth", "Little telepath", "Forest spirit", "Masked spirit", "Retired hitman", "Mind reader", "Kung fu girl", "Cyborg", "Suited assassin", "Caped flyer", "Dark knight", "Web slinger", "Armoured genius", "Dark lord", "Clown prince", "Clawed mutant", "Boy wizard", "The one", "Swamp ogre", "Amazon warrior", "Chemistry teacher", "Gloomy girl", "Little foundling", "Dragon queen");
    }

    public static ArrayList a(bu0 bu0Var, float f) {
        bu0Var.getClass();
        hod hodVar = new hod(new mt0(bu0Var.c, bu0.o[bu0Var.d], bu0.p[bu0Var.e]));
        int i = bu0Var.a;
        int i2 = bu0Var.b;
        if (!bu0Var.g) {
            f = 0.0f;
        }
        k2g.v(f, i, i2, hodVar);
        return hodVar.b;
    }

    public static boolean b(int i, gt5 gt5Var) {
        Iterator it = bu0.h.iterator();
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                return false;
            }
            int iIntValue = ((Number) it.next()).intValue();
            int[] iArr = {0, 6};
            for (int i3 = 0; i3 < 2; i3++) {
                bu0 bu0Var = new bu0(i, iIntValue, iArr[i3], 0, 0, 0, true);
                bu0 bu0Var2 = (bu0) gt5Var.j(bu0Var);
                float[] fArr = {0.0f, 1.5f, 3.0f, 4.5f};
                int i4 = i2;
                for (int i5 = 4; i4 < i5; i5 = 4) {
                    float f = fArr[i4];
                    ArrayList arrayListA = a(bu0Var, f);
                    ArrayList arrayListA2 = a(bu0Var2, f);
                    if (arrayListA.size() != arrayListA2.size()) {
                        return true;
                    }
                    Iterable iterableE = bn1.E(arrayListA);
                    if (!(iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                        Iterator it2 = iterableE.iterator();
                        while (true) {
                            t47 t47Var = (t47) it2;
                            if (!t47Var.u) {
                                break;
                            }
                            int iNextInt = t47Var.nextInt();
                            du0 du0Var = (du0) arrayListA.get(iNextInt);
                            du0 du0Var2 = (du0) arrayListA2.get(iNextInt);
                            int i6 = i2;
                            if (du0Var.b != du0Var2.b || du0Var.d != du0Var2.d || du0Var.c != du0Var2.c || !Arrays.equals(du0Var.a, du0Var2.a)) {
                                return true;
                            }
                            ht0 ht0Var = du0Var.e;
                            int[] iArr2 = ht0Var != null ? ht0Var.g : null;
                            ht0 ht0Var2 = du0Var2.e;
                            if (!Arrays.equals(iArr2, ht0Var2 != null ? ht0Var2.g : null)) {
                                return true;
                            }
                            i2 = i6;
                        }
                    }
                    i4++;
                    i2 = i2;
                }
            }
        }
    }

    public static ArrayList c(bu0 bu0Var, float f) {
        boolean z;
        int i;
        char c;
        float f2;
        char c2;
        char c3;
        float f3;
        float f4;
        float f5;
        int iF0;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        bu0Var.getClass();
        mt0 mt0Var = new mt0(bu0Var.c, bu0.o[bu0Var.d], bu0.p[bu0Var.e]);
        hod hodVar = new hod(mt0Var);
        float f6 = bu0Var.g ? f : 0.0f;
        int i2 = bu0Var.f;
        int i3 = mt0Var.c;
        float f7 = 0.0f;
        hod.b(hodVar, 50.0f, 50.0f, 50.0f, mt0Var.c, 0.0f, hodVar.j(30.0f, 0.0f, 70.0f, 100.0f, fValueOf2, Integer.valueOf(i3), fValueOf, Integer.valueOf(mt0Var.d)), 16);
        boolean z2 = mt0Var.e;
        if (!z2 || i2 == 0) {
            z = z2;
        } else {
            z = z2;
            hod.b(hodVar, 50.0f, 46.0f, 50.0f, -1, 0.0f, hodVar.h(50.0f, 42.0f, 44.0f, 0.42f, dbg.f0(0.4f, i3, -1)), 16);
        }
        byte b2 = 8;
        float f8 = 46.0f;
        int i4 = mt0Var.f;
        if (i2 != 1) {
            float f9 = 6.2831855f;
            float f10 = 0.7f;
            if (i2 == 2) {
                i = 6;
                c = 5;
                int i5 = i4;
                f5 = 0.5f;
                c2 = 0;
                c3 = 4;
                f3 = 0.55f;
                float f11 = 6.2831855f;
                int i6 = 0;
                while (i6 < 9) {
                    float f12 = i6;
                    float fB = k2g.B(f6, f12 / 9.0f, 1);
                    float fSin = (((float) Math.sin((fB * f11) + f12)) * 3.0f) + ((i6 * 37) % 84) + 8.0f;
                    float f13 = 104.0f - (108.0f * fB);
                    float f14 = ((i6 * 13) % 7) + 5.0f;
                    float f15 = f6;
                    hodVar.d(fSin, f13, f14, f14, -1, ((float) Math.sin(fB * 3.1415927f)) * (z ? 0.75f : 0.6f), hodVar.l(fSin, f13, f14, fValueOf2, Integer.valueOf(dbg.B(dbg.f0(f5, i5, -1), 0.9f)), Float.valueOf(0.7f), Integer.valueOf(dbg.B(i5, f5)), fValueOf, Integer.valueOf(dbg.B(i5, f7))));
                    i6++;
                    i5 = i5;
                    f6 = f15;
                    f5 = f5;
                    f11 = 6.2831855f;
                    f7 = 0.0f;
                }
            } else if (i2 == 3) {
                i = 6;
                c = 5;
                f5 = 0.5f;
                c2 = 0;
                c3 = 4;
                f3 = 0.55f;
                int i7 = 0;
                while (true) {
                    byte b3 = 2;
                    if (i7 >= 2) {
                        break;
                    }
                    hod.g(hodVar, i4, (((k2g.U(f6, i7 * 0.5f, 3) * 0.5f) + 0.5f) * 0.55f) + 0.3f, null, new ss(i7, b3), 4);
                    i7++;
                }
            } else {
                float f16 = 0.85f;
                if (i2 == 4) {
                    c3 = 4;
                    i = 6;
                    c = 5;
                    f5 = 0.5f;
                    c2 = 0;
                    f3 = 0.55f;
                    int i8 = z ? -18480 : -1;
                    int i9 = 0;
                    for (int i10 = 8; i9 < i10; i10 = 8) {
                        float f17 = i9;
                        float fB2 = k2g.B(f6, f17 / 8.0f, 1);
                        float f18 = f16;
                        float fSin2 = (((float) Math.sin(b3.b(fB2, f9, 2.0f, f17))) * 4.0f) + (26.0f * fB2) + (((i9 * 29) % 100) - 10.0f);
                        float f19 = (116.0f * fB2) - 8.0f;
                        hodVar.r();
                        hodVar.n((f17 * 40.0f) + (360.0f * fB2 * (i9 % 2 == 0 ? 1 : -1)), fSin2, f19);
                        float fSin3 = (float) Math.sin(fB2 * 3.1415927f);
                        if (fSin3 < 0.0f) {
                            fSin3 = 0.0f;
                        }
                        hod.g(hodVar, i8, (fSin3 * f18) + 0.1f, null, new n30(fSin2, f19, (byte) 2), 4);
                        hodVar.m();
                        i9++;
                        f9 = 6.2831855f;
                        f16 = f18;
                    }
                } else if (i2 != 5) {
                    float fD = b3.d(f6, 0.15f, 0.85f, 0, 6);
                    if (z) {
                        iF0 = dbg.f0(0.35f, i3, -1);
                        f10 = 0.55f;
                    } else {
                        iF0 = -1;
                    }
                    c2 = 0;
                    i = 6;
                    c3 = 4;
                    c = 5;
                    f5 = 0.5f;
                    f3 = 0.55f;
                    hodVar.d(50.0f, 44.0f, 50.0f, 50.0f, -1, fD, hodVar.h(50.0f, 40.0f, 48.0f, f10, iF0));
                } else {
                    c3 = 4;
                    i = 6;
                    c = 5;
                    f5 = 0.5f;
                    c2 = 0;
                    f3 = 0.55f;
                    hod.g(hodVar, i4, 0.55f, null, new gf((f6 / 6.0f) * 13.0f, b2), 4);
                }
            }
            f4 = f5;
            f2 = f6;
        } else {
            i = 6;
            c = 5;
            f8 = 46.0f;
            f2 = f6;
            c2 = 0;
            c3 = 4;
            f3 = 0.55f;
            f4 = 0.5f;
            hodVar.f(i4, z ? 0.5f : 0.55f, hodVar.l(50.0f, 46.0f, 75.0f, fValueOf2, Integer.valueOf(i4), Float.valueOf(0.35f), Integer.valueOf(i4), fValueOf, Integer.valueOf(dbg.B(i4, 0.0f))), new gf((f2 / 6.0f) * 30.0f, (byte) 7));
        }
        float f20 = f2;
        k2g.v(f20, bu0Var.a, bu0Var.b, hodVar);
        Integer numValueOf = Integer.valueOf(dbg.B(-14412257, 0.0f));
        Float fValueOf3 = Float.valueOf(0.72f);
        Integer numValueOf2 = Integer.valueOf(dbg.B(-14412257, 0.0f));
        Integer numValueOf3 = Integer.valueOf(dbg.B(-14412257, z ? f4 : 0.22f));
        Number[] numberArr = new Number[i];
        numberArr[c2] = fValueOf2;
        numberArr[1] = numValueOf;
        numberArr[2] = fValueOf3;
        numberArr[3] = numValueOf2;
        numberArr[c3] = fValueOf;
        numberArr[c] = numValueOf3;
        hod.b(hodVar, 50.0f, 50.0f, 50.0f, -14412257, 0.0f, hodVar.l(50.0f, f8, 56.0f, numberArr), 16);
        Integer numValueOf4 = Integer.valueOf(dbg.B(-1, f3));
        Float fValueOf4 = Float.valueOf(0.42f);
        Integer numValueOf5 = Integer.valueOf(dbg.B(-1, 0.0f));
        Float fValueOf5 = Float.valueOf(0.62f);
        Integer numValueOf6 = Integer.valueOf(dbg.B(-14412257, 0.0f));
        Integer numValueOf7 = Integer.valueOf(dbg.B(-14412257, 0.34f));
        Number[] numberArr2 = new Number[8];
        numberArr2[c2] = fValueOf2;
        numberArr2[1] = numValueOf4;
        numberArr2[2] = fValueOf4;
        numberArr2[3] = numValueOf5;
        numberArr2[c3] = fValueOf5;
        numberArr2[c] = numValueOf6;
        numberArr2[i] = fValueOf;
        numberArr2[7] = numValueOf7;
        hod.x(hodVar, -1, 1.1f, 0.0f, hodVar.j(50.0f, 0.0f, 50.0f, 100.0f, numberArr2), new p60((byte) 15), 4);
        float fS = k2g.S(f20, 4.7f, 5.5f);
        float fZ = (k2g.z(fS) * 190.0f) - 45.0f;
        hodVar.r();
        hodVar.n(18.0f, 50.0f, 50.0f);
        float fSin4 = (float) Math.sin(fS * 3.1415927f);
        if (fSin4 < 0.0f) {
            fSin4 = 0.0f;
        }
        float f21 = fSin4 * (z ? 0.3f : 0.42f);
        float f22 = fZ - 13.0f;
        float f23 = fZ + 13.0f;
        Integer numValueOf8 = Integer.valueOf(dbg.B(-1, 0.0f));
        Float fValueOf6 = Float.valueOf(f4);
        Integer numValueOf9 = Integer.valueOf(dbg.B(-1, 0.0f));
        Number[] numberArr3 = new Number[i];
        numberArr3[c2] = fValueOf2;
        numberArr3[1] = numValueOf8;
        numberArr3[2] = fValueOf6;
        numberArr3[3] = -1;
        numberArr3[c3] = fValueOf;
        numberArr3[c] = numValueOf9;
        ht0 ht0VarJ = hodVar.j(f22, 0.0f, f23, 0.0f, numberArr3);
        god godVar = new god(hodVar);
        godVar.e(f22, -30.0f);
        godVar.d(f23, -30.0f);
        godVar.d(f23, 130.0f);
        godVar.d(f22, 130.0f);
        godVar.m();
        du0 du0Var = new du0(godVar.c(), -1, 0.0f, f21, ht0VarJ);
        ArrayList arrayList = hodVar.b;
        arrayList.add(du0Var);
        hodVar.m();
        return arrayList;
    }
}
