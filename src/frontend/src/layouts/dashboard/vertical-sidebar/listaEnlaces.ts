// icons
import { GoldOutlined, UserOutlined } from '@ant-design/icons-vue';
import { AddressBookIcon, ChartBarIcon } from "vue-tabler-icons";

export interface EnlaceType {
    encabezado?: string;
    titulo?: string;
    subtitulo?: string;
    icono?: object;
    ruta?: string;
    divider?: boolean;
    chip?: string;
    chipColor?: string;
    chipVariant?: NonNullable<"flat" | "text" | "elevated" | "tonal" | "outlined" | "plain">;
    chipIcon?: string;
    subEnlaces?: EnlaceType[];
    desactivado?: boolean;
    tipo?: string;
}

const listaEnlaces: EnlaceType[] = [
    {encabezado: 'Administración'},
    {
        titulo: 'Administrar',
        icono: AddressBookIcon,
        subEnlaces: [{
            titulo: 'Listar Rol',
            ruta: '/rol/lista'
        }, {
            titulo: 'Administrar Categoria',
            ruta: '/categoria/administrar-categorias'
        }, {
             titulo: 'Formulario Pago',
             ruta: '/inicio/pago'
         }
        ]
    },

    /* {
         titulo: 'Dashboard',
         icono: DashboardOutlined,
         ruta: '/dashboard/default',
         subEnlaces: [
             {
                 titulo: 'Default',
                 ruta: '/dashboard/default'
             },
             {
                 titulo: 'Analytics',
                 ruta: '/dashboard/analytics'
             }
         ]
     },*/
    {
        titulo: 'Administrar Persona',
        icono: UserOutlined,
        ruta: '/persona/administrar-personas'
    },
    {
        titulo: 'Administrar Cursos',
        icono: GoldOutlined,
        ruta: '/curso/administrar-cursos'
    },
    {
        titulo: 'Administrar Tutor',
        icono: GoldOutlined,
        ruta: '/tutor/administrar-tutor'
    },
    {
        titulo: 'Noticias',
        icono: AddressBookIcon,
        subEnlaces: [{
            titulo: 'Administrar Noticias',
            ruta: '/noticia/administrar-noticias'
        }]
    },
    {
        titulo: 'Estadisticas',
        icono: ChartBarIcon,
        subEnlaces: [{
            titulo: 'Cursos',
            ruta: '/estadisticas/matriculas-por-curso'
        }, {
            titulo: 'Estudiantes',
            ruta: '/estadisticas/estudiantes'
        }]
    },
];

export default listaEnlaces;
