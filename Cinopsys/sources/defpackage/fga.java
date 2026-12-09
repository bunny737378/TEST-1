package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fga implements i9e {
    public static final fga a = new fga();

    @Override // defpackage.i9e
    public final String a() {
        return "kotlin.Nothing";
    }

    @Override // defpackage.i9e
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // defpackage.i9e
    public final dtk e() {
        return idg.H;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.i9e
    public final int f() {
        return 0;
    }

    @Override // defpackage.i9e
    public final String g(int i) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public final int hashCode() {
        return (idg.H.hashCode() * 31) - 1818355776;
    }

    @Override // defpackage.i9e
    public final List i(int i) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // defpackage.i9e
    public final i9e j(int i) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // defpackage.i9e
    public final boolean k(int i) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public final String toString() {
        return "NothingSerialDescriptor";
    }
}
