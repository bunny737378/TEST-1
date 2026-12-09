package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends a implements Serializable {
    public static final d0 d = new d0();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    private d0() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.Chronology
    public final List A() {
        return j$.time.b.c(g0.values());
    }

    @Override // j$.time.chrono.Chronology
    public final j C(int i) {
        if (i == 0) {
            return g0.BEFORE_BE;
        }
        if (i == 1) {
            return g0.BE;
        }
        j$.time.h.b("Invalid era: ", i);
        return null;
    }

    @Override // j$.time.chrono.Chronology
    public final int E(j jVar, int i) {
        if (jVar instanceof g0) {
            return jVar == g0.BE ? i : 1 - i;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDate I(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof f0 ? (f0) temporalAccessor : new f0(LocalDate.H(temporalAccessor));
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDate L() {
        return new f0(LocalDate.H(LocalDate.b0(j$.time.b.d())));
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDateTime M(TemporalAccessor temporalAccessor) {
        return super.M(temporalAccessor);
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDate P(int i, int i2, int i3) {
        return new f0(LocalDate.of(i - 543, i2, i3));
    }

    @Override // j$.time.chrono.a, j$.time.chrono.Chronology
    public final ChronoLocalDate R(Map map, j$.time.format.c0 c0Var) {
        return (f0) super.R(map, c0Var);
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoZonedDateTime S(Instant instant, ZoneId zoneId) {
        return i.H(this, instant, zoneId);
    }

    @Override // j$.time.chrono.Chronology
    public final boolean V(long j) {
        return p.d.V(j - 543);
    }

    @Override // j$.time.chrono.Chronology
    public final String getId() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDate q(long j) {
        return new f0(LocalDate.ofEpochDay(j));
    }

    @Override // j$.time.chrono.Chronology
    public final String u() {
        return "buddhist";
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoZonedDateTime v(TemporalAccessor temporalAccessor) {
        return super.v(temporalAccessor);
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDate w(int i, int i2) {
        return new f0(LocalDate.c0(i - 543, i2));
    }

    public Object writeReplace() {
        return new b0((byte) 1, this);
    }

    @Override // j$.time.chrono.Chronology
    public final j$.time.temporal.p z(ChronoField chronoField) {
        int i = c0.a[chronoField.ordinal()];
        if (i == 1) {
            j$.time.temporal.p pVar = ChronoField.PROLEPTIC_MONTH.b;
            return j$.time.temporal.p.f(pVar.a + 6516, pVar.d + 6516);
        }
        if (i == 2) {
            j$.time.temporal.p pVar2 = ChronoField.YEAR.b;
            return j$.time.temporal.p.g(1L, (-(pVar2.a + 543)) + 1, pVar2.d + 543);
        }
        if (i != 3) {
            return chronoField.b;
        }
        j$.time.temporal.p pVar3 = ChronoField.YEAR.b;
        return j$.time.temporal.p.f(pVar3.a + 543, pVar3.d + 543);
    }
}
