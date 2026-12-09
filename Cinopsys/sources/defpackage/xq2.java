package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface xq2 {
    default Object A(mr2 mr2Var, ja3 ja3Var) {
        return null;
    }

    default Set B() {
        return null;
    }

    boolean E();

    boolean H();

    rg5 I();

    Object J(yth ythVar, String str, boolean z, ii iiVar);

    Object O(yth ythVar, String str, boolean z, ojg ojgVar);

    Object P(mr2 mr2Var, long j, iyc iycVar, ja3 ja3Var);

    rg5 Q();

    default Object T(yth ythVar, String str, boolean z, euh euhVar, ja3 ja3Var) {
        return O(ythVar, str, z, (ojg) ja3Var);
    }

    default boolean X() {
        return true;
    }

    default boolean Y() {
        return false;
    }

    Object Z(mr2 mr2Var, long j, ja3 ja3Var);

    Object b0(yth ythVar, ja3 ja3Var);

    default int c0() {
        return 5;
    }

    default Object d(mr2 mr2Var, String str, boolean z, euh euhVar, ja3 ja3Var) {
        return i(mr2Var, str, z, (ii) ja3Var);
    }

    default boolean d0() {
        return false;
    }

    default Object f(yth ythVar, String str, boolean z, euh euhVar, ii iiVar) {
        return J(ythVar, str, z, iiVar);
    }

    Object i(mr2 mr2Var, String str, boolean z, ii iiVar);

    default boolean k() {
        return true;
    }

    Object o(long j, vu2 vu2Var);

    default Set q(mr2 mr2Var) {
        mr2Var.getClass();
        return B();
    }

    Object r(mr2 mr2Var, String str, int i, String str2, la3 la3Var);

    Object s(long j, la3 la3Var);

    default Object u(long j, ja3 ja3Var, String str) {
        return null;
    }

    rg5 x();
}
