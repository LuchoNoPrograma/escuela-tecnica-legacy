/* tslint:disable */
/* eslint-disable */
// Generated using typescript-generator version 3.2.1263 on 2024-10-23 11:49:28.

export interface ArancelDto extends Serializable {
  idArancel?: number;
  arancelCurso?: number;
  arancelCetificado?: number;
  nivelAcademicoDto?: NivelAcademicoDto;
  cursoDto?: CursoDto;
}

export interface CategoriaDto {
  estado?: Estado;
  idCategoria?: number;
  nombre?: string;
}

export interface CursoDto {
  idCurso?: number;
  nombreCurso?: string;
  fechaInicio?: Date;
  fechaInicioText?: string;
  fechaFin?: Date;
  fechaFinText?: string;
  fechaLimitePreinscripcion?: Date;
  fechaLimitePreinscripcionText?: string;
  estado?: Estado;
  afiche?: string;
  plantilla?: string;
  expositor?: string;
  cargaHoraria?: string;
  plCredencial?: string;
  fichaTecnica?: string;
  nroInscritosTutores?: number;
  nroInscritosMatriculas?: number;
  nroPragrama?: string;
  periodo?: number;
  gestion?: number;
  unidad?: UnidadDto;
  nivel?: NivelDto;
  categoria?: CategoriaDto;
  modalidad?: ModalidadDto;
  costos?: ArancelDto[];
  listaTurnos?: TurnoDto[];
}

export interface CursoPublicoArancelDto extends Serializable {
  arancelCurso?: number;
  arancelCetificado?: number;
  nivelAcademicoNivel?: string;
}

export interface CursoPublicoDto extends Serializable {
  idCurso?: number;
  nombreCurso?: string;
  fechaInicio?: Date;
  fechaFin?: Date;
  fechaLimitePreinscripcion?: Date;
  afiche?: string;
  cargaHoraria?: string;
  fichaTecnica?: string;
  tutors?: CursoPublicoTutorDto[];
  aranceles?: CursoPublicoArancelDto[];
  unidadNombreUnidad?: string;
  modalidadNombre?: string;
  categoriaNombre?: string;
  listaTurnos?: TurnoDto[];
}

export interface CursoPublicoTutorDto extends Serializable {
  nivelAcademicoNivel?: string;
  personaNombre?: string;
  personaPaterno?: string;
  personaMaterno?: string;
  estado?: Estado;
}

export interface DescuentoDto extends Serializable {
  idDescuento?: number;
  monto?: string;
  descripcion?: string;
  cursoDto?: CursoDto;
}

export interface DetallePagoDto {
  idDetallePago?: number;
  debe?: number;
  habe?: number;
  observacion?: string;
  comprobanteArchivo?: string;
  comprobanteCodigo?: string;
  nombreDepositante?: string;
  pagoDto?: PagoDto;
}

export interface ErrorApiDto {
  timestamp?: string;
  status?: number;
  error?: string;
  trace?: string;
  message?: string;
  path?: string;
}

export interface EstudianteDto extends Serializable {
  estado?: Estado;
  idEstudiante?: number;
  persona?: PersonaSimpleDto;
}

export interface FormCursoDto {
  listaUnidad?: UnidadDto[];
  listaCategoria?: CategoriaDto[];
  listaModalidad?: ModalidadDto[];
  listaNivel?: NivelDto[];
}

export interface InstitucionDto {
  idInstitucion?: number;
  nombre?: string;
  estado?: Estado;
}

export interface MatriculaDto {
  idMatricula?: number;
  certificado?: string;
  digital?: string;
  plantilla?: string;
  credencial?: string;
  estado?: Estado;
  fechaMatriculacion?: Date;
  horaMatriculacion?: Date;
  matriculaComprobante?: string;
  certificadoComprobante?: string;
  personaDto?: PersonaSimpleDto;
  nivelAcademicoDto?: NivelAcademicoDto;
}

export interface MatriculaEmailDto extends Serializable {
  estado?: Estado;
  idMatricula?: number;
  personaSimpleDto?: PersonaSimpleDto;
  curso?: CursoDto;
}

export interface ModalidadDto {
  idModalidad?: number;
  nombre?: string;
  estado?: Estado;
}

export interface NivelAcademicoDto extends Serializable {
  idNivelAcademico?: number;
  nivel?: string;
  sigla?: string;
}

export interface NivelDto {
  idNivel?: number;
  nombre?: string;
  tipo?: string;
  estado?: Estado;
}

export interface NoticiaDto extends Serializable {
  idNoticia?: number;
  titulo?: string;
  imagen?: string;
  resumen?: string;
  enlace?: string;
  fecha?: string;
  fechaText?: string;
}

export interface PagoDto {
  idPago?: number;
  nroCuotas?: number;
  habe?: number;
  tipoPago?: TIpoPagoDto;
}

export interface PersonaSimpleDto {
  idPersona?: number;
  nombre?: string;
  paterno?: string;
  materno?: string;
  ci?: string;
  correo?: string;
  telefono?: string;
  direccion?: string;
  fechaNacimiento?: Date;
  sexo?: Sexo;
  nombreCompleto?: string;
  tutorPersona?: TutorDto;
  cursoDto?: CursoDto;
  nivelAcademicoDto?: NivelAcademicoDto;
  matricula?: MatriculaDto;
  institucionDto?: InstitucionDto;
}

export interface PreinscripcionDto extends Serializable {
  idPreinscripcion?: number;
  hora?: Date;
  fecha?: Date;
  curso?: CursoDto;
  persona?: PersonaSimpleDto;
  nivelAcademico?: NivelAcademicoDto;
  institucionDto?: InstitucionDto;
  nroComprobante?: number;
  fechaDeposito?: Date;
  turno?: TurnoDto;
  observacion?: string;
}

export interface RolDto extends Serializable {
  idRol?: number;
  nombre?: string;
}

export interface Serializable {}

export interface TIpoPagoDto {}

export interface TurnoDto {
  idTurno?: number;
  nombre?: string;
}

export interface TutorDto {
  idTutor?: number;
  cv?: string;
  certificado?: string;
  digital?: string;
  plantilla?: string;
  estado?: Estado;
  personaDto?: PersonaSimpleDto;
  nivelAcademicoDto?: NivelAcademicoDto;
  cursoDto?: CursoDto;
}

export interface UnidadDto {
  idUnidad?: number;
  nombreUnidad?: string;
  sigla?: string;
}

export interface UsuarioDto {
  idUsuario?: number;
  nombreUsuario?: string;
  contrasena?: string;
  fotoPerfil?: string;
  token?: string;
  personaSimpleDto?: PersonaSimpleDto;
}

export interface UsuarioIniciarSesionDto {
  nombreUsuario?: string;
  contrasena?: string;
}

export type Estado =
  | 'ACTIVO'
  | 'ELIMINADO'
  | 'ADMITIDO'
  | 'REPROBADO'
  | 'APROBADO'
  | 'FINALIZADO'
  | 'VIGENTE'
  | 'EN_REVISION'
  | 'RECHAZADO'
  | 'VETADO';

export type Sexo = 'MASCULINO' | 'FEMENINO';
