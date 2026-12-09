package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoField;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends a implements Serializable {
    public static final s d = new s();
    private static final long serialVersionUID = 459996390165777884L;

    private s() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.Chronology
    public final List A() {
        v[] vVarArr = v.e;
        return j$.time.b.c((v[]) Arrays.copyOf(vVarArr, vVarArr.length));
    }

    @Override // j$.time.chrono.Chronology
    public final j C(int i) {
        return v.s(i);
    }

    @Override // j$.time.chrono.Chronology
    public final int E(j jVar, int i) {
        if (!(jVar instanceof v)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        v vVar = (v) jVar;
        int year = (vVar.b.getYear() + i) - 1;
        if (i == 1 || (year >= -999999999 && year <= 999999999 && year >= vVar.b.getYear() && jVar == v.q(LocalDate.of(year, 1, 1)))) {
            return year;
        }
        j$.time.h.a("Invalid yearOfEra value");
        return 0;
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDate I(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof u ? (u) temporalAccessor : new u(LocalDate.H(temporalAccessor));
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDate L() {
        return new u(LocalDate.H(LocalDate.b0(j$.time.b.d())));
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDateTime M(TemporalAccessor temporalAccessor) {
        return super.M(temporalAccessor);
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDate P(int i, int i2, int i3) {
        return new u(LocalDate.of(i, i2, i3));
    }

    @Override // j$.time.chrono.a, j$.time.chrono.Chronology
    public final ChronoLocalDate R(Map map, j$.time.format.c0 c0Var) {
        return (u) super.R(map, c0Var);
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoZonedDateTime S(Instant instant, ZoneId zoneId) {
        return i.H(this, instant, zoneId);
    }

    @Override // j$.time.chrono.Chronology
    public final boolean V(long j) {
        return p.d.V(j);
    }

    @Override // j$.time.chrono.a
    public final ChronoLocalDate Z(Map map, j$.time.format.c0 c0Var) {
        u uVarZ;
        ChronoField chronoField = ChronoField.ERA;
        Long l = (Long) map.get(chronoField);
        v vVarS = l != null ? v.s(z(chronoField).a(l.longValue(), chronoField)) : null;
        ChronoField chronoField2 = ChronoField.YEAR_OF_ERA;
        Long l2 = (Long) map.get(chronoField2);
        int iA = l2 != null ? z(chronoField2).a(l2.longValue(), chronoField2) : 0;
        if (vVarS == null && l2 != null && !map.containsKey(ChronoField.YEAR) && c0Var != j$.time.format.c0.STRICT) {
            v[] vVarArr = v.e;
            vVarS = ((v[]) Arrays.copyOf(vVarArr, vVarArr.length))[((v[]) Arrays.copyOf(vVarArr, vVarArr.length)).length - 1];
        }
        if (l2 != null && vVarS != null) {
            ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
            if (map.containsKey(chronoField3)) {
                ChronoField chronoField4 = ChronoField.DAY_OF_MONTH;
                if (map.containsKey(chronoField4)) {
                    map.remove(chronoField);
                    map.remove(chronoField2);
                    if (c0Var == j$.time.format.c0.LENIENT) {
                        return new u(LocalDate.of((vVarS.b.getYear() + iA) - 1, 1, 1)).X(Math.subtractExact(((Long) map.remove(chronoField3)).longValue(), 1L), ChronoUnit.MONTHS).X(Math.subtractExact(((Long) map.remove(chronoField4)).longValue(), 1L), ChronoUnit.DAYS);
                    }
                    int iA2 = z(chronoField3).a(((Long) map.remove(chronoField3)).longValue(), chronoField3);
                    int iA3 = z(chronoField4).a(((Long) map.remove(chronoField4)).longValue(), chronoField4);
                    if (c0Var != j$.time.format.c0.SMART) {
                        LocalDate localDate = u.d;
                        LocalDate localDateOf = LocalDate.of((vVarS.b.getYear() + iA) - 1, iA2, iA3);
                        if (!localDateOf.Y(vVarS.b) && vVarS == v.q(localDateOf)) {
                            return new u(vVarS, iA, localDateOf);
                        }
                        j$.time.h.a("year, month, and day not valid for Era");
                        return null;
                    }
                    if (iA < 1) {
                        j$.time.h.b("Invalid YearOfEra: ", iA);
                        return null;
                    }
                    int year = (vVarS.b.getYear() + iA) - 1;
                    try {
                        uVarZ = new u(LocalDate.of(year, iA2, iA3));
                    } catch (DateTimeException unused) {
                        uVarZ = new u(LocalDate.of(year, iA2, 1)).Z(new j$.time.f((byte) 6));
                    }
                    if (uVarZ.b == vVarS || uVarZ.h(ChronoField.YEAR_OF_ERA) <= 1 || iA <= 1) {
                        return uVarZ;
                    }
                    throw new DateTimeException("Invalid YearOfEra for Era: " + vVarS + " " + iA);
                }
            }
            ChronoField chronoField5 = ChronoField.DAY_OF_YEAR;
            if (map.containsKey(chronoField5)) {
                map.remove(chronoField);
                map.remove(chronoField2);
                if (c0Var == j$.time.format.c0.LENIENT) {
                    return new u(LocalDate.c0((vVarS.b.getYear() + iA) - 1, 1)).X(Math.subtractExact(((Long) map.remove(chronoField5)).longValue(), 1L), ChronoUnit.DAYS);
                }
                int iA4 = z(chronoField5).a(((Long) map.remove(chronoField5)).longValue(), chronoField5);
                LocalDate localDate2 = u.d;
                LocalDate localDate3 = vVarS.b;
                LocalDate localDateC0 = iA == 1 ? LocalDate.c0(localDate3.getYear(), (vVarS.b.U() + iA4) - 1) : LocalDate.c0((localDate3.getYear() + iA) - 1, iA4);
                if (!localDateC0.Y(vVarS.b) && vVarS == v.q(localDateC0)) {
                    return new u(vVarS, iA, localDateC0);
                }
                j$.time.h.a("Invalid parameters");
            }
        }
        return null;
    }

    @Override // j$.time.chrono.Chronology
    public final String getId() {
        return "Japanese";
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDate q(long j) {
        return new u(LocalDate.ofEpochDay(j));
    }

    @Override // j$.time.chrono.Chronology
    public final String u() {
        return "japanese";
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoZonedDateTime v(TemporalAccessor temporalAccessor) {
        return super.v(temporalAccessor);
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoLocalDate w(int i, int i2) {
        return new u(LocalDate.c0(i, i2));
    }

    public Object writeReplace() {
        return new b0((byte) 1, this);
    }

    @Override // j$.time.chrono.Chronology
    public final j$.time.temporal.p z(ChronoField chronoField) {
        switch (r.a[chronoField.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                j$.time.h.d("Unsupported field: ", chronoField);
                return null;
            case 5:
                v[] vVarArr = v.e;
                int year = vVarArr[vVarArr.length - 1].b.getYear();
                int year2 = 1000000000 - vVarArr[vVarArr.length - 1].b.getYear();
                int year3 = vVarArr[0].b.getYear();
                int i = 1;
                while (true) {
                    v[] vVarArr2 = v.e;
                    if (i >= vVarArr2.length) {
                        return j$.time.temporal.p.g(1L, year2, 999999999 - year);
                    }
                    v vVar = vVarArr2[i];
                    year2 = Math.min(year2, (vVar.b.getYear() - year3) + 1);
                    year3 = vVar.b.getYear();
                    i++;
                }
                break;
            case 6:
                v vVar2 = v.d;
                long j = ChronoField.DAY_OF_YEAR.b.c;
                long jMin = j;
                for (v vVar3 : v.e) {
                    long jMin2 = Math.min(jMin, (vVar3.b.T() - vVar3.b.U()) + 1);
                    jMin = vVar3.r() != null ? Math.min(jMin2, vVar3.r().b.U() - 1) : jMin2;
                }
                return j$.time.temporal.p.g(1L, jMin, ChronoField.DAY_OF_YEAR.b.d);
            case 7:
                return j$.time.temporal.p.f(u.d.getYear(), 999999999L);
            case 8:
                long j2 = v.d.a;
                v[] vVarArr3 = v.e;
                return j$.time.temporal.p.f(j2, vVarArr3[vVarArr3.length - 1].a);
            default:
                return chronoField.b;
        }
    }
}
