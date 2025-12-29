# ==================== VARIABLES ====================

variable "aws_region" {
  description = "Región de AWS donde desplegar la infraestructura"
  type        = string
  default     = "us-east-1"
}

variable "environment" {
  description = "Entorno de despliegue (dev, staging, prod)"
  type        = string
  default     = "dev"
}

variable "project_name" {
  description = "Nombre del proyecto"
  type        = string
  default     = "franchise-api"
}

variable "vpc_cidr" {
  description = "CIDR block para la VPC"
  type        = string
  default     = "10.0.0.0/16"
}

variable "availability_zones" {
  description = "Zonas de disponibilidad a utilizar"
  type        = list(string)
  default     = ["us-east-1a", "us-east-1b"]
}

variable "container_port" {
  description = "Puerto del contenedor de la aplicación"
  type        = number
  default     = 8080
}

variable "container_cpu" {
  description = "CPU units para el contenedor (1024 = 1 vCPU)"
  type        = number
  default     = 256
}

variable "container_memory" {
  description = "Memoria en MB para el contenedor"
  type        = number
  default     = 512
}

variable "desired_count" {
  description = "Número deseado de instancias del servicio"
  type        = number
  default     = 2
}

variable "docdb_instance_class" {
  description = "Clase de instancia para DocumentDB"
  type        = string
  default     = "db.t3.medium"
}

variable "docdb_master_username" {
  description = "Usuario master de DocumentDB"
  type        = string
  default     = "admin"
  sensitive   = true
}

variable "docdb_master_password" {
  description = "Contraseña master de DocumentDB"
  type        = string
  sensitive   = true
}
