package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface t0 extends ot3 {
    @Override // defpackage.ot3
    default void a(String str) {
        str.getClass();
        h().c(new q53(str));
    }

    default zu1 build() {
        return new zu1(h().b);
    }

    vc0 h();

    t0 s();
}
